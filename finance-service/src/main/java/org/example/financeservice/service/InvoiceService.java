package org.example.financeservice.service;

import lombok.RequiredArgsConstructor;
import org.example.financeservice.dto.finance.CreateInvoiceRequest;
import org.example.financeservice.dto.finance.InvoiceResponse;
import org.example.financeservice.dto.finance.InvoiceTotalResponse;
import org.example.financeservice.dto.finance.RegisterTransactionRequest;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class InvoiceService {

    public void createInvoice(CreateInvoiceRequest request) {
        throw new UnsupportedOperationException("Invoice creation will be implemented in the next step.");
    }

    public InvoiceResponse getInvoiceById(Long id) {
        throw new UnsupportedOperationException("Invoice lookup will be implemented in the next step.");
    }

    public InvoiceTotalResponse getInvoiceTotal(Long id) {
        throw new UnsupportedOperationException("Invoice total calculation will be implemented in the next step.");
    }

    public void registerTransaction(Long invoiceId, RegisterTransactionRequest request) {
        throw new UnsupportedOperationException("Transaction registration will be implemented in the next step.");
    }
}
