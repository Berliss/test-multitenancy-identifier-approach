package com.blueskies.testmultitenancyidentifierapproach.controllers;

import com.blueskies.testmultitenancyidentifierapproach.domain.request.CreatePersonRequest;
import com.blueskies.testmultitenancyidentifierapproach.domain.response.CreatePersonResponse;
import com.blueskies.testmultitenancyidentifierapproach.domain.response.GetPersonResponse;
import com.blueskies.testmultitenancyidentifierapproach.service.api.PersonService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("api/v1/person")
public class PersonController {

    private final PersonService personService;

    @GetMapping
    public ResponseEntity<Iterable<GetPersonResponse>> getAllPersons() {
        return ResponseEntity.ok(personService.getAllPersons());
    }

    @GetMapping("/{id}")
    public ResponseEntity<GetPersonResponse> getPersonById(@PathVariable Long id) {
        return ResponseEntity.ok(personService.getPersonById(id));
    }

    @PostMapping
    public ResponseEntity<CreatePersonResponse> createPerson(@Valid @RequestBody CreatePersonRequest createPersonRequest) {
        return ResponseEntity.status(HttpStatus.CREATED).body(personService.createPerson(createPersonRequest));
    }
}
