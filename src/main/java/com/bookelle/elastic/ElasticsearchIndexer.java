package com.bookelle.elastic;

import com.bookelle.event.appointment.AppointmentEvent;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.*;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

@Slf4j
@Component
@RequiredArgsConstructor
public class ElasticsearchIndexer {

    private final RestTemplate restTemplate = new RestTemplate();
    private final ObjectMapper objectMapper;

    public void index(String indexName, String json) {
        try {
            String url = "http://elasticsearch:9200/" + indexName + "/_doc";

            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);

            HttpEntity<String> entity = new HttpEntity<>(json, headers);

            ResponseEntity<String> response =
                    restTemplate.exchange(url, HttpMethod.POST, entity, String.class);

            if (response.getStatusCode().is2xxSuccessful()) {
                log.info("✔ Indexed event in [{}]: {}", indexName, json);
            } else {
                log.error("❌ Failed to index event in [{}]. Response: {}", indexName, response);
            }

        } catch (Exception e) {
            log.error("❌ Elasticsearch indexing failed for index: " + indexName, e);
        }
    }
    public void indexLatest(AppointmentEvent event) {
        try {
            String url = "http://elasticsearch:9200/appointments_latest/_doc/" + event.appointmentId();

            String json = objectMapper.writeValueAsString(event);

            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);

            HttpEntity<String> entity = new HttpEntity<>(json, headers);

            restTemplate.exchange(url, HttpMethod.PUT, entity, String.class);

            log.info("✔ Latest appointment state updated for ID {}: {}", event.appointmentId(), json);

        } catch (Exception e) {
            log.error("❌ Failed to index latest state for appointment " + event.appointmentId(), e);
        }
    }

}
