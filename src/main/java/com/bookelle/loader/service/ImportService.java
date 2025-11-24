package com.bookelle.loader.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Isolation;
import org.springframework.transaction.annotation.Transactional;
import com.bookelle.loader.facade.ImportStatusFacade;
import com.bookelle.loader.importer.PersonImporter;
import com.bookelle.loader.model.ImportStatus;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

@Service
@RequiredArgsConstructor
@Slf4j
public class ImportService {

    private final ImportStatusFacade importStatusFacade;
    private final List<PersonImporter> personImporters;

    @Value("${import.max.active}")
    private int maxActiveImports;

    @Transactional
    public ImportStatus startImport(String fileName) {
        return importStatusFacade.saveAndFlush(new ImportStatus(fileName));
    }

    @Transactional
    @Async("peopleImportExecutor")
    public void importPeople(InputStream fileReader, int importId) {
        importStatusFacade.checkAndStartImport(importId, maxActiveImports);
        AtomicInteger counter = new AtomicInteger(0);
        AtomicLong start = new AtomicLong(System.currentTimeMillis());

        try (BufferedReader reader = new BufferedReader(new InputStreamReader(fileReader))) {
            reader.lines().forEach(line -> {
                processLine(line);
                countTime(counter, start, importId);
            });

            importStatusFacade.updateToSuccess(importId, counter.get());

        } catch (Exception e) {
            log.error("Error during import", e);
            importStatusFacade.updateToFail(importId, e.getMessage(), counter.get());
            throw new IllegalStateException("Rollback", e);
        }
    }

    private void countTime(AtomicInteger counter, AtomicLong start, int importId) {
        int progress = counter.incrementAndGet();
        if (progress % 10000 == 0) {
            long now = System.currentTimeMillis();
            log.info("Imported: {} records in {} ms", progress, (now - start.get()));
            start.set(now);
            importStatusFacade.updateProgress(importId, progress);
        }
    }

    public void processLine(String line) {
        try {
            if (line.toLowerCase().startsWith("type")) {
                return;
            }
            String[] fields = line.split(";");
            String type = fields[0].trim().toLowerCase();
            PersonImporter importer = personImporters.stream()
                    .filter(pi -> pi.supports(type))
                    .findFirst()
                    .orElseThrow(() -> new IllegalArgumentException("Unknown type: " + type));

            importer.process(fields);
        } catch (Exception e) {
            log.error("Line processing error: {}", line, e);
            throw e;
        }
    }

    @Transactional(readOnly = true, isolation = Isolation.READ_UNCOMMITTED)
    public ImportStatus findById(int id) {
        return importStatusFacade.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Import not found"));
    }
}


