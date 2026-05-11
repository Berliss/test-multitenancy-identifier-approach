package com.blueskies.testmultitenancyidentifierapproach.service.api;

import com.blueskies.testmultitenancyidentifierapproach.domain.request.CreatePersonRequest;
import com.blueskies.testmultitenancyidentifierapproach.domain.response.CreatePersonResponse;
import com.blueskies.testmultitenancyidentifierapproach.domain.response.GetPersonResponse;

import java.util.List;

public interface PersonService {
    List<GetPersonResponse> getAllPersons();
    GetPersonResponse getPersonById(Long id);
    CreatePersonResponse createPerson(CreatePersonRequest createPersonRequest);
}
