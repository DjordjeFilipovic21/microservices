package org.example.bookingservice.service;

import lombok.RequiredArgsConstructor;
import org.example.bookingservice.dto.cancellationpolicy.CancellationPolicyResponse;
import org.example.bookingservice.dto.cancellationpolicy.CreateCancellationPolicyRequest;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CancellationPolicyService {

    public void createPolicy(CreateCancellationPolicyRequest request) {
        throw new UnsupportedOperationException("Cancellation policy creation will be implemented in the next step.");
    }

    public List<CancellationPolicyResponse> getAllPolicies() {
        throw new UnsupportedOperationException("Cancellation policy listing will be implemented in the next step.");
    }

    public CancellationPolicyResponse getPolicyById(Long id) {
        throw new UnsupportedOperationException("Cancellation policy lookup will be implemented in the next step.");
    }
}
