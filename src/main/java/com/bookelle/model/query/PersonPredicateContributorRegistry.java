package com.bookelle.model.query;

import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

@Component
@RequiredArgsConstructor
public class PersonPredicateContributorRegistry {

    private final Map<String, PersonPredicateContributor> contributors;

    @Autowired
    public PersonPredicateContributorRegistry(List<PersonPredicateContributor> list) {
        this.contributors = list.stream()
                .collect(Collectors.toMap(c -> c.getType().toLowerCase(), c -> c));
    }

    public Optional<PersonPredicateContributor> findByType(String type) {
        return Optional.ofNullable(contributors.get(type.toLowerCase()));
    }
}
