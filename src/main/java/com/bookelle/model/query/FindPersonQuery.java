package com.bookelle.model.query;

import com.querydsl.core.BooleanBuilder;
import com.querydsl.core.types.Predicate;
import jakarta.servlet.http.HttpServletRequest;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import lombok.extern.slf4j.Slf4j;
import com.bookelle.generated.example.model.query.QPerson;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Getter
@Setter
@ToString
@Slf4j
public class FindPersonQuery {

    private String type;
    private String firstName;
    private String lastName;
    private String email;
    private String phoneNumber;

    private Map<String, Object> specificFilters = new HashMap<>();

    public void initializeSpecificFilters(HttpServletRequest request) {
        request.getParameterMap().forEach((key, values) -> {
            if (!List.of("type", "firstName", "lastName", "email", "phoneNumber").contains(key)) {
                specificFilters.put(key, values[0]);
            }
        });
    }

    public Predicate toPredicate(PersonPredicateContributorRegistry registry) {
        BooleanBuilder builder = new BooleanBuilder();

        if (firstName != null && !firstName.isBlank()) {
            builder.and(QPerson.person.firstName.containsIgnoreCase(firstName));
        }
        if (lastName != null && !lastName.isBlank()) {
            builder.and(QPerson.person.lastName.containsIgnoreCase(lastName));
        }
        if (email != null && !email.isBlank()) {
            builder.and(QPerson.person.email.containsIgnoreCase(email));
        }
        if (phoneNumber != null && !phoneNumber.isBlank()) {
            builder.and(QPerson.person.phoneNumber.containsIgnoreCase(phoneNumber));
        }

        if (type != null && !type.isBlank()) {
            registry.findByType(type)
                    .ifPresentOrElse(
                            contributor -> contributor.contribute(builder, specificFilters),
                            () -> log.warn("Unknown person type '{}'. Skipping specific filter.", type)
                    );
        }

        return builder;
    }
}