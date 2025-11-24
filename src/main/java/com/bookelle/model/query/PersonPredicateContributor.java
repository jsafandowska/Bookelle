package com.bookelle.model.query;


import com.querydsl.core.BooleanBuilder;

import java.util.Map;

import com.querydsl.core.types.Predicate;
import org.springframework.stereotype.Component;

@Component
public interface PersonPredicateContributor {
    String getType();

    Predicate contribute(BooleanBuilder conditions, Map<String, Object> specificFilters);
}
