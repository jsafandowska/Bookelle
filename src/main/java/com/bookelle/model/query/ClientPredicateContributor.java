package com.bookelle.model.query;

import com.querydsl.core.BooleanBuilder;
import com.querydsl.core.types.Predicate;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import com.bookelle.generated.example.model.query.QPerson;
import com.bookelle.generated.example.model.query.QClient; // ✔ poprawna wersja


import java.util.Map;
import java.util.function.Consumer;

@Component
@Slf4j
public class ClientPredicateContributor implements PersonPredicateContributor {

    @Override
    public String getType() {
        return "client";
    }

    @Override
    public Predicate contribute(BooleanBuilder builder, Map<String, Object> filters) {
        builder.and(QPerson.person.type.eq("client"));
//        QClient client = QClient.client;
        com.bookelle.model.QClient client = QClient.client;
        handleFilter(filters, "minVisits", val ->
                builder.and(client.clientAppointments.size().goe(Integer.parseInt(val.toString())))
        );

        handleFilter(filters, "maxVisits", val ->
                builder.and(client.clientAppointments.size().loe(Integer.parseInt(val.toString())))
        );

        return builder;
    }

    private void handleFilter(Map<String, Object> filters, String key, Consumer<Object> action) {
        if (filters.containsKey(key)) {
            try {
                action.accept(filters.get(key));
            } catch (Exception e) {
                log.warn("Invalid filter for '{}': {}", key, filters.get(key));
            }
        }
    }
}