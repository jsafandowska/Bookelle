package com.bookelle.loader.importer;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import com.bookelle.model.Client;
import com.bookelle.repository.PersonRepository;
import java.time.LocalDate;

@Service
@RequiredArgsConstructor
public class ClientImporter implements PersonImporter {

    private final PersonRepository personRepository;

    @Override
    public boolean supports(String type) {
        return "client".equalsIgnoreCase(type);
    }

    @Override
    public void process(String[] fields) {
        String firstName = fields[1].trim();
        String lastName = fields[2].trim();
        LocalDate dateOfBirth = LocalDate.parse(fields[3].trim());
        String email = fields[4].trim();
        String phoneNumber = fields[5].trim();

        Client client = new Client("client", firstName, lastName, dateOfBirth, email, phoneNumber);
        personRepository.save(client);
    }
}
