package org.example.financeservice.service;

import lombok.RequiredArgsConstructor;
import org.example.financeservice.dto.finance.CreateTaxRateRequest;
import org.example.financeservice.dto.finance.TaxRateResponse;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TaxRateService {

    public void createTaxRate(CreateTaxRateRequest request) {
        throw new UnsupportedOperationException("Tax rate creation will be implemented in the next step.");
    }

    public List<TaxRateResponse> getAllTaxRates() {
        throw new UnsupportedOperationException("Tax rate listing will be implemented in the next step.");
    }

    public TaxRateResponse getTaxRateById(Long id) {
        throw new UnsupportedOperationException("Tax rate lookup will be implemented in the next step.");
    }
}
