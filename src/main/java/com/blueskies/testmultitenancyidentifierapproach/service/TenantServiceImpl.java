package com.blueskies.testmultitenancyidentifierapproach.service;

import com.blueskies.testmultitenancyidentifierapproach.domain.response.GetTenantResponse;
import com.blueskies.testmultitenancyidentifierapproach.persistence.common.repositories.TenantRepository;
import com.blueskies.testmultitenancyidentifierapproach.service.api.TenantService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@RequiredArgsConstructor
@Service
public class TenantServiceImpl implements TenantService {

    private final TenantRepository tenantRepository;

    @Override
    public List<GetTenantResponse> getAllTenants() {
        return tenantRepository.findAll().stream()
                .map(tenant -> GetTenantResponse.builder().id(tenant.getId().toString()).name(tenant.getName()).build())
                .toList();
    }

}
