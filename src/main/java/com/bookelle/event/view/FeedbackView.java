package com.bookelle.event.view;

import com.bookelle.model.Feedback;

import java.time.LocalDateTime;

public record FeedbackView(
        Long feedbackId,
        AppointmentView appointment,
        FeedbackAuthorView author,
        int rating,
        String content,
        LocalDateTime createdAt
) {
public static FeedbackView from(Feedback feedback) {
    return new FeedbackView(
            feedback.getId(),
            AppointmentView.from(feedback.getAppointment()),
            FeedbackAuthorView.from(feedback.getAuthor()),
            feedback.getRating(),
            feedback.getContent(),
            feedback.getCreatedAt()
    );
}
}

