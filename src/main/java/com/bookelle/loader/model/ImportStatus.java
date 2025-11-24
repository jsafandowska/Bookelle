package com.bookelle.loader.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@NoArgsConstructor
public class ImportStatus {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private LocalDateTime submitDate;
    private LocalDateTime startDate;
    @Enumerated(EnumType.STRING)
    private Status status;
    private LocalDateTime finishDate;
    private String failedReason;
    private int processed;
    private String fileName;
    private long processedRows;

    public ImportStatus(String fileName) {
        this.submitDate = LocalDateTime.now();
        this.status = Status.NEW;
        this.fileName = fileName;
    }

    public enum Status {
        NEW, PROCESSING, SUCCESS, FAILED
    }
}
