package com.bookelle.controller;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import com.bookelle.model.command.CreatePersonCommand;
import com.bookelle.model.command.UpdatePersonCommand;
import com.bookelle.model.dto.PersonDto;
import com.bookelle.model.query.FindPersonQuery;
import com.bookelle.service.PersonService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@Slf4j
@RestController
@RequestMapping("api/v1/people")
@RequiredArgsConstructor
public class PersonController {

    private final PersonService personService;

        @GetMapping
        public ResponseEntity<Page<PersonDto>> findAll(
                @ModelAttribute FindPersonQuery query,
                @PageableDefault Pageable pageable,
                HttpServletRequest request
        ) {
            query.initializeSpecificFilters(request);
            Page<PersonDto> result = personService.findPeople(query, pageable);
            return ResponseEntity.ok(result);
        }


    @PostMapping
    public ResponseEntity<PersonDto> addPerson(@RequestBody @Valid CreatePersonCommand command) {
        return ResponseEntity.status(HttpStatus.CREATED).body(personService.createPerson(command));
    }

        @PutMapping("/{id}")
        public ResponseEntity<PersonDto> updatePerson(@PathVariable int id, @RequestBody @Valid UpdatePersonCommand command) {
            log.info("updatePerson({}, {})", id, command);
            return ResponseEntity.status(HttpStatus.OK)
                    .body(personService.updatePerson(id, command));
        }
}


