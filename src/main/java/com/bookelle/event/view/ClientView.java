package com.bookelle.event.view;

import com.bookelle.model.Client;

public record ClientView(
        Integer id,
        String firstName,
        String lastName,
        String email
) {
    public static ClientView from(Client c) {
        return new ClientView(
                c.getId(),
                c.getFirstName(),
                c.getLastName(),
                c.getEmail()
        );
    }
}
