package com.bookelle.repository;

import com.querydsl.core.types.Predicate;
import com.bookelle.model.Person;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.querydsl.QuerydslPredicateExecutor;

public interface PersonRepository extends JpaRepository<Person, Integer>, QuerydslPredicateExecutor<Person> {
    @Override
    @EntityGraph(attributePaths = "clientAppointments")
    Page<Person> findAll(Predicate predicate, Pageable pageable);
}
