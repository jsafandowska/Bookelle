package com.bookelle.kafka.consumer;

import com.bookelle.elastic.ElasticsearchIndexer;
import com.bookelle.event.appointment.AppointmentEvent;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
@Slf4j
public class EventConsumer {
    private final ElasticsearchIndexer indexer;
    private final ObjectMapper objectMapper;

    @KafkaListener(
            topics = "appointments",
            groupId = "bookelle-group",
            containerFactory = "kafkaListenerContainerFactory"
    )
    public void consumeAppointmentEvents(String eventJson) {
        log.info("📥 Received APPOINTMENT event: {}", eventJson);

        try {
            AppointmentEvent event = objectMapper.readValue(eventJson, AppointmentEvent.class);

            indexer.index("appointments", eventJson);
            indexer.indexLatest(event);

        } catch (Exception e) {
            log.error("❌ Failed to process APPOINTMENT event JSON", e);
        }
    }

    @KafkaListener(
            topics = "feedback",
            groupId = "bookelle-group",
            containerFactory = "kafkaListenerContainerFactory"
    )
    public void consumeFeedbackEvents(String event) {
        log.info("📥 Received FEEDBACK event: {}", event);
        indexer.index("feedback", event);

    }
}

