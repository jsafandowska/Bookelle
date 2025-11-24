package com.bookelle.facade;

import lombok.RequiredArgsConstructor;
import com.bookelle.model.Clinic;
import com.bookelle.model.Employee;
import com.bookelle.model.dto.EmployeeDto;
import com.bookelle.model.Role;
import com.bookelle.repository.ClinicRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.Map;

@RequiredArgsConstructor
@Service
public class EmployeeFacade implements PersonFacade<Employee, EmployeeDto> {

    private final ClinicRepository clinicRepository;

    @Override
    public Employee createPersonInternal(Map<String, String> parameters) {
        Employee employee = new Employee();
        employee.setFirstName(parameters.get("firstName"));
        employee.setLastName(parameters.get("lastName"));
        employee.setDateOfBirth(LocalDate.parse(parameters.get("dateOfBirth")));
        employee.setEmail(parameters.get("email"));
        employee.setPhoneNumber(parameters.get("phoneNumber"));

        String roleStr = parameters.get("role");
        if (roleStr == null) {
            throw new IllegalArgumentException("Missing required field: role");
        }
        employee.setRole(Role.valueOf(roleStr.toUpperCase()));

        String clinicIdStr = parameters.get("clinicId");
        if (clinicIdStr == null) {
            throw new IllegalArgumentException("Missing required field: clinicId");
        }

        Integer clinicId = Integer.parseInt(clinicIdStr);
        Clinic clinic = clinicRepository.findById(clinicId)
                .orElseThrow(() -> new IllegalArgumentException("Clinic not found with id: " + clinicId));
        employee.setClinic(clinic);
        return employee;
    }

    @Override
    public <T> Employee updatePerson(Employee employee, Map<String, T> updates) {
        updates.forEach((key, value) -> {
            switch (key) {
                case "firstName" -> employee.setFirstName((String) value);
                case "lastName" -> employee.setLastName((String) value);
                case "dateOfBirth" -> employee.setDateOfBirth(LocalDate.parse(value.toString()));
                case "email" -> employee.setEmail((String) value);
                case "phoneNumber" -> employee.setPhoneNumber((String) value);
                case "role" -> employee.setRole(Role.valueOf(value.toString().toUpperCase()));
                case "clinicId" -> {
                    Integer clinicId = Integer.parseInt(value.toString());
                    Clinic clinic = clinicRepository.findById(clinicId)
                            .orElseThrow(() -> new IllegalArgumentException("Clinic not found with id: " + clinicId));
                    employee.setClinic(clinic);
                }
                default -> throw new IllegalArgumentException("Invalid field: " + key);
            }
        });
        return employee;
    }

    @Override
    public EmployeeDto toDto(Employee employee) {
        Long clinicId = null;
        if (employee.getClinic() != null) {
            clinicId = employee.getClinic().getId();
        }
        return new EmployeeDto(
                employee.getId(),
                employee.getFirstName(),
                employee.getLastName(),
                employee.getDateOfBirth(),
                employee.getEmail(),
                employee.getPhoneNumber(),
                employee.getVersion(),
                employee.getRole(),
                clinicId
        );
    }
}
