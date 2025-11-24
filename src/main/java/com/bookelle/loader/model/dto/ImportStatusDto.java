package com.bookelle.loader.model.dto;

import com.bookelle.loader.model.ImportStatus;
import java.time.LocalDateTime;

public record ImportStatusDto(
        int id,
        LocalDateTime submitDate,
        LocalDateTime startDate,
        ImportStatus.Status status,
        LocalDateTime finishDate,
        String failedReason,
        int processed,
        String fileName,
        long processedRows
) {
    public static ImportStatusDto toDto(ImportStatus importStatus) {
        return new ImportStatusDto(
                importStatus.getId(),
                importStatus.getSubmitDate(),
                importStatus.getStartDate(),
                importStatus.getStatus(),
                importStatus.getFinishDate(),
                importStatus.getFailedReason(),
                importStatus.getProcessed(),
                importStatus.getFileName(),
                importStatus.getProcessedRows()
        );
    }
}
