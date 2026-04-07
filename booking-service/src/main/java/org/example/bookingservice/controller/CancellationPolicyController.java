package org.example.bookingservice.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.bookingservice.dto.cancellationpolicy.CancellationPolicyResponse;
import org.example.bookingservice.dto.cancellationpolicy.CreateCancellationPolicyRequest;
import org.example.bookingservice.service.CancellationPolicyService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1/cancellation-policies")
@RequiredArgsConstructor
public class CancellationPolicyController {

    private final CancellationPolicyService cancellationPolicyService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public void createPolicy(@Valid @RequestBody CreateCancellationPolicyRequest request) {
        cancellationPolicyService.createPolicy(request);
    }

    @GetMapping
    public List<CancellationPolicyResponse> getAllPolicies() {
        return cancellationPolicyService.getAllPolicies();
    }

    @GetMapping("/{id}")
    public CancellationPolicyResponse getPolicyById(@PathVariable Long id) {
        return cancellationPolicyService.getPolicyById(id);
    }
}
