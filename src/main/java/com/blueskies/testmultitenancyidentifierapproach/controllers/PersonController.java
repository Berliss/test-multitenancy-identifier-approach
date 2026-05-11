package com.blueskies.testmultitenancyidentifierapproach.controllers;

import com.blueskies.testmultitenancyidentifierapproach.entities.Person;
import com.blueskies.testmultitenancyidentifierapproach.repositories.PersonRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("api/v1/person")
public class PersonController {
    private final PersonRepository personRepository;

    @GetMapping("/{id}")
    public String getFirstName(@PathVariable Long id) {
        Person person = personRepository.findById(id).get();
        return person.toString();
    }
}
