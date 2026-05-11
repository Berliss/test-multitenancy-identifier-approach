package com.blueskies.testmultitenancyidentifierapproach.persistence.per_tenant.repositories;

import com.blueskies.testmultitenancyidentifierapproach.persistence.per_tenant.entities.PersonEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PersonRepository extends JpaRepository<PersonEntity, Long> {
}
