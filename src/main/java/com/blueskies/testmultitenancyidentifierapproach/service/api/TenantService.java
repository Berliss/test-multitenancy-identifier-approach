package com.blueskies.testmultitenancyidentifierapproach.service.api;

import com.blueskies.testmultitenancyidentifierapproach.domain.response.GetTenantResponse;

import java.util.List;

public interface TenantService {
    List<GetTenantResponse> getAllTenants();
}
