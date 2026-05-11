package com.blueskies.testmultitenancyidentifierapproach.repositories;

import com.blueskies.testmultitenancyidentifierapproach.entities.Person;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PersonRepository extends JpaRepository<Person, Long> {
    Person findByFirstName(String firstName);
}
