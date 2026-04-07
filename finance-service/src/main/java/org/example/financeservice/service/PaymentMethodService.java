package org.example.financeservice.service;

import lombok.RequiredArgsConstructor;
import org.example.financeservice.dto.finance.CreatePaymentMethodRequest;
import org.example.financeservice.dto.finance.PaymentMethodResponse;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PaymentMethodService {

    public void createPaymentMethod(CreatePaymentMethodRequest request) {
        throw new UnsupportedOperationException("Payment method creation will be implemented in the next step.");
    }

    public List<PaymentMethodResponse> getAllPaymentMethods() {
        throw new UnsupportedOperationException("Payment method listing will be implemented in the next step.");
    }

    public PaymentMethodResponse getPaymentMethodById(Long id) {
        throw new UnsupportedOperationException("Payment method lookup will be implemented in the next step.");
    }
}
