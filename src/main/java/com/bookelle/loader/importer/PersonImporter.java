package com.bookelle.loader.importer;

public interface PersonImporter {
    boolean supports(String type);

    void process(String[] fields);
}
