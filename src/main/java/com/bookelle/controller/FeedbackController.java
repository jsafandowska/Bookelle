package com.bookelle.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import com.bookelle.model.Feedback;
import com.bookelle.model.command.CreateFeedbackCommand;
import com.bookelle.model.dto.FeedbackDto;
import com.bookelle.service.FeedbackService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/feedback")
@RequiredArgsConstructor
public class FeedbackController {

    private final FeedbackService feedbackService;

    @PostMapping
    public ResponseEntity<FeedbackDto> addFeedback(@RequestBody @Valid CreateFeedbackCommand command) {
        Feedback feedback = feedbackService.addFeedback(command);
        return ResponseEntity.status(HttpStatus.CREATED).body(FeedbackDto.toDto(feedback));
    }

    @DeleteMapping("/{feedbackId}")
    public ResponseEntity<Void> deleteFeedback(@PathVariable Integer feedbackId) {
        feedbackService.deleteFeedback(feedbackId);
        return ResponseEntity.noContent().build();
    }
}
