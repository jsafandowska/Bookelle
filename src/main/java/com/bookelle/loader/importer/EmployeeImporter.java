package com.bookelle.loader.importer;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;;
import java.time.LocalDate;
import com.bookelle.model.Clinic;
import com.bookelle.model.Employee;
import com.bookelle.model.Role;
import com.bookelle.repository.ClinicRepository;
import com.bookelle.repository.PersonRepository;

@Service
@RequiredArgsConstructor
public class EmployeeImporter implements PersonImporter {

    private final PersonRepository personRepository;
    private final ClinicRepository clinicRepository;

    @Override
    public boolean supports(String type) {
        return "employee".equalsIgnoreCase(type);
    }

    @Override
    public void process(String[] fields) {
        String firstName = fields[1].trim();
        String lastName = fields[2].trim();
        LocalDate dateOfBirth = LocalDate.parse(fields[3].trim());
        String email = fields[4].trim();
        String phoneNumber = fields[5].trim();
        String roleRaw = fields[6].trim();
        Integer clinicId = Integer.parseInt(fields[7].trim());
        Role role = Role.valueOf(roleRaw.toUpperCase());
        Clinic clinic = clinicRepository.findById(clinicId)
                .orElseThrow(() -> new IllegalArgumentException("Clinic not found with id: " + clinicId));
        Employee employee = new Employee("employee", firstName, lastName, dateOfBirth, email, phoneNumber, role, clinic);
        personRepository.save(employee);
    }
}
