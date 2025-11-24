package com.bookelle.model.command;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

public record CreateFeedbackCommand(
        Integer appointmentId,
        Integer authorId,
        @NotNull @Min(1) @Max(10) int rating,
        String content
) {
}
