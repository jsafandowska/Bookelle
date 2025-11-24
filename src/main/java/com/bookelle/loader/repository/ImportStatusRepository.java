package com.bookelle.loader.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import com.bookelle.loader.model.ImportStatus;

import java.util.List;


public interface ImportStatusRepository extends JpaRepository<ImportStatus, Integer> {

    @Query("SELECT i FROM ImportStatus i WHERE i.status = 'PROCESSING'")
    List<ImportStatus> findAllProcessing();
}
