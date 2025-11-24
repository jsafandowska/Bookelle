package com.bookelle.loader.facade;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.redisson.api.RLock;
import org.redisson.api.RSemaphore;
import org.redisson.api.RedissonClient;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;
import com.bookelle.loader.repository.ImportStatusRepository;
import com.bookelle.loader.model.ImportStatus;
import java.time.LocalDateTime;
import java.util.Optional;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;


@Service
@RequiredArgsConstructor
@Slf4j
public class ImportStatusFacade {

    private final ImportStatusRepository importStatusRepository;
    private final RedissonClient redissonClient;
    private final ReentrantLock localLock = new ReentrantLock();
    private final Condition importFinished = localLock.newCondition();


    public Optional<ImportStatus> findById(int id) {
        return importStatusRepository.findById(id);
    }

    public ImportStatus saveAndFlush(ImportStatus importStatus) {
        return importStatusRepository.saveAndFlush(importStatus);
    }

    @Transactional(propagation = Propagation.REQUIRES_NEW)
    public void updateToProcessing(int id) {
        ImportStatus importStatus = importStatusRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("Invalid import ID"));
        importStatus.setStatus(ImportStatus.Status.PROCESSING);
        importStatus.setStartDate(LocalDateTime.now());
        importStatusRepository.saveAndFlush(importStatus);
    }

    @Transactional(propagation = Propagation.REQUIRES_NEW)
    public void updateProgress(int id, int progress) {
        ImportStatus importStatus = importStatusRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("Invalid import ID"));
        importStatus.setProcessed(progress);
        importStatus.setProcessedRows(progress);
        importStatusRepository.saveAndFlush(importStatus);
    }

    @Transactional(propagation = Propagation.REQUIRES_NEW)
    public void updateToSuccess(int id, int processed) {
        ImportStatus importStatus = importStatusRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("Invalid import ID"));
        importStatus.setStatus(ImportStatus.Status.SUCCESS);
        importStatus.setFinishDate(LocalDateTime.now());
        importStatus.setProcessed(processed);
        importStatus.setProcessedRows(processed);
        importStatusRepository.saveAndFlush(importStatus);
        RSemaphore semaphore = redissonClient.getSemaphore("importSemaphore");
        semaphore.release();
    }

    @Transactional(propagation = Propagation.REQUIRES_NEW)
    public void updateToFail(int id, String message, int processed) {
        ImportStatus importStatus = importStatusRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("Invalid import ID"));
        importStatus.setFinishDate(LocalDateTime.now());
        importStatus.setStatus(ImportStatus.Status.FAILED);
        importStatus.setFailedReason(message);
        importStatus.setProcessed(processed);
        importStatusRepository.saveAndFlush(importStatus);
        RSemaphore semaphore = redissonClient.getSemaphore("importSemaphore");
        semaphore.release();
    }

    @Transactional(propagation = Propagation.REQUIRES_NEW)
    public void checkAndStartImport(int importId, int maxActiveImports) {
        RLock lock = redissonClient.getLock("importLock");
        boolean locked = false;
        try {
            locked = lock.tryLock(5, TimeUnit.SECONDS);
            if (!locked) {
                throw new IllegalStateException("Failed to acquire the import lock. Please try again.");
            }
            RSemaphore semaphore = redissonClient.getSemaphore("importSemaphore");
            semaphore.trySetPermits(maxActiveImports);
            boolean acquired = semaphore.tryAcquire(30, TimeUnit.SECONDS);
            if (!acquired) {
                throw new IllegalStateException("Too many active imports. Please try again later.");
            }
            updateToProcessing(importId);
            log.info(">>> Import {} has been started", importId);

        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new IllegalStateException("Thread was interrupted while waiting for a free slot.", e);
        } finally {
            if (locked && lock.isHeldByCurrentThread()) {
                lock.unlock();
            }
        }
    }
}
