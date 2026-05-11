package com.blueskies.testmultitenancyidentifierapproach.controllers;

import com.blueskies.testmultitenancyidentifierapproach.domain.response.GetTenantResponse;
import com.blueskies.testmultitenancyidentifierapproach.service.api.TenantService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("api/v1/tenant")
public class TenantController {

    private final TenantService tenantService;

    @GetMapping
    public ResponseEntity<List<GetTenantResponse>> getAllTenants() {
        return ResponseEntity.ok(tenantService.getAllTenants());
    }

}
