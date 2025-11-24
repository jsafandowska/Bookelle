package com.bookelle.loader.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import com.bookelle.loader.model.ImportStatus;
import com.bookelle.loader.model.dto.ImportStatusDto;
import com.bookelle.loader.service.ImportService;

import java.io.IOException;

@RestController
@RequestMapping("api/v1/import")
@RequiredArgsConstructor
public class ImportController {

    private final ImportService importService;

    @PostMapping("/people")
    public ResponseEntity<ImportStatusDto> importPeople(@RequestPart("people") MultipartFile file) throws IOException {
        ImportStatus actualImport = importService.startImport(file.getName());
        importService.importPeople(file.getInputStream(), actualImport.getId());
        return ResponseEntity.status(HttpStatus.ACCEPTED).body(ImportStatusDto.toDto(actualImport));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ImportStatusDto> getImportStatus(@PathVariable int id) {
        ImportStatus actualImport = importService.findById(id);
        return ResponseEntity.status(HttpStatus.OK).body(ImportStatusDto.toDto(actualImport));
    }
}
