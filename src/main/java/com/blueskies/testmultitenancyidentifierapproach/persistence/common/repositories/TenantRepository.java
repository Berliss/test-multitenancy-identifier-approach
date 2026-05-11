package com.blueskies.testmultitenancyidentifierapproach.persistence.common.repositories;

import com.blueskies.testmultitenancyidentifierapproach.persistence.common.entities.TenantEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TenantRepository extends JpaRepository<TenantEntity, Long> {
}
