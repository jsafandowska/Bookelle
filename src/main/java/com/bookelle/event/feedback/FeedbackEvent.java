package com.bookelle.event.feedback;

import com.bookelle.event.view.AppointmentView;
import com.bookelle.event.view.FeedbackAuthorView;

import java.time.LocalDateTime;

public record FeedbackEvent(
        Long feedbackId,
        AppointmentView appointment,
        FeedbackAuthorView author,
        int rating,
        String content,
        LocalDateTime createdAt
) {
}

