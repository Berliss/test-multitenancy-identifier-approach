package com.blueskies.testmultitenancyidentifierapproach.service;

import com.blueskies.testmultitenancyidentifierapproach.domain.request.CreatePersonRequest;
import com.blueskies.testmultitenancyidentifierapproach.domain.response.CreatePersonResponse;
import com.blueskies.testmultitenancyidentifierapproach.domain.response.GetPersonResponse;
import com.blueskies.testmultitenancyidentifierapproach.persistence.per_tenant.entities.PersonEntity;
import com.blueskies.testmultitenancyidentifierapproach.persistence.per_tenant.repositories.PersonRepository;
import com.blueskies.testmultitenancyidentifierapproach.service.api.PersonService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Slf4j
@RequiredArgsConstructor
@Service
public class PersonServiceImpl implements PersonService {

    private final PersonRepository personRepository;

    @Override
    public List<GetPersonResponse> getAllPersons() {
        return personRepository.findAll().stream().map(personEntity -> GetPersonResponse.builder()
                .id(personEntity.getId())
                .firstName(personEntity.getFirstName())
                .lastName(personEntity.getLastName())
                .build()).toList();
    }

    @Override
    public GetPersonResponse getPersonById(Long id) {
        PersonEntity personEntityFound = personRepository.findById(id).orElseThrow(() -> new RuntimeException("Person not found"));
        return GetPersonResponse.builder()
                .id(personEntityFound.getId())
                .firstName(personEntityFound.getFirstName())
                .lastName(personEntityFound.getLastName())
                .build();
    }

    @Override
    public CreatePersonResponse createPerson(CreatePersonRequest createPersonRequest) {
        PersonEntity personEntityCreated = personRepository.save(PersonEntity.builder()
                .firstName(createPersonRequest.getFirstName())
                .lastName(createPersonRequest.getLastName())
                .build());
        return CreatePersonResponse.builder()
                .id(personEntityCreated.getId())
                .firstName(personEntityCreated.getFirstName())
                .lastName(personEntityCreated.getLastName())
                .build();
    }

}
