package org.example.financeservice.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.financeservice.dto.finance.CreateTaxRateRequest;
import org.example.financeservice.dto.finance.TaxRateResponse;
import org.example.financeservice.service.TaxRateService;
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
@RequestMapping("/api/v1/tax-rates")
@RequiredArgsConstructor
public class TaxRateController {

    private final TaxRateService taxRateService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public void createTaxRate(@Valid @RequestBody CreateTaxRateRequest request) {
        taxRateService.createTaxRate(request);
    }

    @GetMapping
    public List<TaxRateResponse> getAllTaxRates() {
        return taxRateService.getAllTaxRates();
    }

    @GetMapping("/{id}")
    public TaxRateResponse getTaxRateById(@PathVariable Long id) {
        return taxRateService.getTaxRateById(id);
    }
}
