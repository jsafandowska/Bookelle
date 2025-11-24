package com.bookelle.model.query;
import com.querydsl.core.BooleanBuilder;
import com.querydsl.core.types.Predicate;
import lombok.extern.slf4j.Slf4j;
import com.bookelle.generated.example.model.query.QEmployee;
import com.bookelle.generated.example.model.query.QPerson;
import org.springframework.stereotype.Component;
import java.util.Map;
import java.util.function.Consumer;

import com.bookelle.generated.example.model.query.QClinic;
@Component
@Slf4j
public class EmployeePredicateContributor implements PersonPredicateContributor {

    @Override
    public String getType() {
        return "employee";
    }

    @Override
    public Predicate contribute(BooleanBuilder builder, Map<String, Object> filters) {
        builder.and(QPerson.person.type.eq("employee"));
        com.bookelle.model.QEmployee employee = QEmployee.employee;
        QClinic clinic = QClinic.clinic;

        handleFilter(filters, "clinicId", val ->
                builder.and(employee.clinic.id.eq(Long.parseLong(val.toString())))
        );

        handleFilter(filters, "clinicName", val ->
                builder.and(employee.clinic.name.lower().contains(val.toString().toLowerCase()))
        );

        handleFilter(filters, "roleName", val ->
                builder.and(employee.role.stringValue().equalsIgnoreCase(val.toString()))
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
