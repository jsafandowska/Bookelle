package com.bookelle.event.view;


import com.bookelle.model.Person;

public record FeedbackAuthorView(
        Integer id,
        String firstName,
        String lastName,
        String email
) {
    public static FeedbackAuthorView from(Person p) {
        if (p == null) return null;

        return new FeedbackAuthorView(
                p.getId(),
                p.getFirstName(),
                p.getLastName(),
                p.getEmail()
        );
    }
}
