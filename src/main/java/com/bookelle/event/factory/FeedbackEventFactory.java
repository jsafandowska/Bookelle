package com.bookelle.event.factory;

import com.bookelle.event.feedback.FeedbackEvent;
import com.bookelle.event.view.*;
import com.bookelle.model.Feedback;
import org.springframework.stereotype.Component;


@Component
public class FeedbackEventFactory {

    public FeedbackEvent created(Feedback f) {
        return new FeedbackEvent(
                f.getId(),
                AppointmentView.from(f.getAppointment()),
                FeedbackAuthorView.from(f.getAuthor()),
                f.getRating(),
                f.getContent(),
                f.getCreatedAt()
        );
    }
}