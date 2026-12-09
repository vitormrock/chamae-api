package com.chamae.api.tenant;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/tenants")
@RequiredArgsConstructor

public class TenantController {

    private final TenantService tenantService;

    @PostMapping
    public Tenant create(@Valid @RequestBody TenantCreateDTO dto) {

         return tenantService.createTenant(dto);

    }
}