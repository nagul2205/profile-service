package com.profile.service.controller;

import com.profile.service.dto.EmpProfile;
import com.profile.service.servce.ProfileService;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/profiles")
public class ProfileController {
    @Autowired
    private ProfileService service;

    @GetMapping("/{id}")
    public ResponseEntity<EmpProfile> getEmpProfile(@PathVariable Long id) {
        return ResponseEntity.ok(service.getDetails(id));
    }
}
