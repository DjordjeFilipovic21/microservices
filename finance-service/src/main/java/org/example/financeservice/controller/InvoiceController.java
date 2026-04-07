package org.example.financeservice.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.financeservice.dto.finance.CreateInvoiceRequest;
import org.example.financeservice.dto.finance.InvoiceResponse;
import org.example.financeservice.dto.finance.InvoiceTotalResponse;
import org.example.financeservice.dto.finance.RegisterTransactionRequest;
import org.example.financeservice.service.InvoiceService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/invoices")
@RequiredArgsConstructor
public class InvoiceController {

    private final InvoiceService invoiceService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public void createInvoice(@Valid @RequestBody CreateInvoiceRequest request) {
        invoiceService.createInvoice(request);
    }

    @GetMapping("/{id}")
    public InvoiceResponse getInvoiceById(@PathVariable Long id) {
        return invoiceService.getInvoiceById(id);
    }

    @GetMapping("/{id}/total")
    public InvoiceTotalResponse getInvoiceTotal(@PathVariable Long id) {
        return invoiceService.getInvoiceTotal(id);
    }

    @PostMapping("/{id}/transactions")
    @ResponseStatus(HttpStatus.CREATED)
    public void registerTransaction(@PathVariable Long id,
                                    @Valid @RequestBody RegisterTransactionRequest request) {
        invoiceService.registerTransaction(id, request);
    }
}
