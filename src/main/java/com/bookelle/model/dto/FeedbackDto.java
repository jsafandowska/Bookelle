package com.bookelle.model.dto;

import com.bookelle.model.Feedback;


public record FeedbackDto(
        int rating,
        String content,
        String authorFullName,
        Long appointmentId
) {


    public static FeedbackDto toDto(Feedback feedback) {
        return new FeedbackDto(
                feedback.getRating(),
                feedback.getContent(),
                feedback.getAuthor().getFirstName() + " " + feedback.getAuthor().getLastName(),
                feedback.getAppointment().getId()
        );
    }


}
