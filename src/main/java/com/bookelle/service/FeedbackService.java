package com.bookelle.service;

import com.bookelle.event.factory.AppointmentEventFactory;
import com.bookelle.event.factory.FeedbackEventFactory;
import com.bookelle.event.feedback.FeedbackEvent;
import com.bookelle.kafka.producer.EventProducer;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import com.bookelle.model.Appointment;
import com.bookelle.model.Feedback;
import com.bookelle.model.Person;
import com.bookelle.model.command.CreateFeedbackCommand;
import com.bookelle.repository.AppointmentRepository;
import com.bookelle.repository.FeedbackRepository;
import com.bookelle.repository.PersonRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Slf4j
public class FeedbackService {


    private final FeedbackRepository feedbackRepository;
    private final AppointmentRepository appointmentRepository;
    private final PersonRepository personRepository;
    private final FeedbackEventFactory eventFactory;
    private final EventProducer eventProducer;

    @Transactional
    public Feedback addFeedback(CreateFeedbackCommand command) {
        Appointment appointment = appointmentRepository.findById(command.appointmentId())
                .orElseThrow(() -> new IllegalArgumentException("Appointment not found with id: " + command.appointmentId()));

        Person author = personRepository.findById(command.authorId())
                .orElseThrow(() -> new IllegalArgumentException("Author not found with id: " + command.authorId()));
        boolean isAuthorEmployeeOfAppointment =
                appointment.getEmployee().getId() == (author.getId());

        boolean isAuthorClientOfAppointment =
                appointment.getClient().getId() == (author.getId());

        if (!isAuthorEmployeeOfAppointment && !isAuthorClientOfAppointment) {
            throw new IllegalArgumentException(
                    "Only the employee or the client assigned to this appointment can leave feedback."
            );
        }
        Feedback feedback = new Feedback();
        feedback.setAppointment(appointment);
        feedback.setAuthor(author);
        feedback.setRating(command.rating());
        feedback.setContent(command.content());

        Feedback saved = feedbackRepository.save(feedback);

        FeedbackEvent event = eventFactory.created(feedback);
        eventProducer.send("feedback", event);
        return saved;
    }

    @Transactional
    public void deleteFeedback(Integer id) {
        if (!feedbackRepository.existsById(id)) {
            throw new IllegalArgumentException("Feedback not found with id: " + id);
        }
        feedbackRepository.deleteById(id);
    }
}

