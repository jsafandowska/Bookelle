package com.bookelle.facade;

import lombok.RequiredArgsConstructor;
import com.bookelle.model.Client;
import com.bookelle.model.dto.ClientDto;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class ClientFacade implements PersonFacade<Client, ClientDto> {


    @Override
    public Client createPersonInternal(Map<String, String> parameters) {
        Client client = new Client();
        client.setFirstName(parameters.get("firstName"));
        client.setLastName(parameters.get("lastName"));
        client.setDateOfBirth(LocalDate.parse(parameters.get("dateOfBirth")));
        client.setEmail(parameters.get("email"));
        client.setPhoneNumber(parameters.get("phoneNumber"));
        return client;
    }

    @Override
    public <T> Client updatePerson(Client client, Map<String, T> updates) {
        updates.forEach((key, value) -> {
            switch (key) {
                case "firstName" -> client.setFirstName((String) value);
                case "lastName" -> client.setLastName((String) value);
                case "dateOfBirth" -> client.setDateOfBirth(LocalDate.parse(value.toString()));
                case "email" -> client.setEmail((String) value);
                case "phoneNumber" -> client.setPhoneNumber((String) value);
                default -> throw new IllegalArgumentException("Invalid field: " + key);
            }
        });
        return client;
    }

    @Override
    public ClientDto toDto(Client client) {
        long  amountOfAppointments = client.getClientAppointments().size();
        return new ClientDto(
                client.getId(),
                client.getFirstName(),
                client.getLastName(),
                client.getDateOfBirth(),
                client.getEmail(),
                client.getPhoneNumber(),
                client.getVersion(),
                amountOfAppointments
        );
    }
}
