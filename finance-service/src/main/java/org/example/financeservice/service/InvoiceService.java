package org.example.financeservice.service;

import lombok.RequiredArgsConstructor;
import org.example.financeservice.dto.finance.CreateInvoiceRequest;
import org.example.financeservice.dto.finance.InvoiceResponse;
import org.example.financeservice.dto.finance.InvoiceTotalResponse;
import org.example.financeservice.dto.finance.RegisterTransactionRequest;
import org.example.financeservice.entity.Invoice;
import org.example.financeservice.entity.PaymentMethod;
import org.example.financeservice.entity.TaxRate;
import org.example.financeservice.entity.Transaction;
import org.example.financeservice.entity.enums.InvoiceStatus;
import org.example.financeservice.exception.BadRequestException;
import org.example.financeservice.exception.ResourceNotFoundException;
import org.example.financeservice.mapper.InvoiceMapper;
import org.example.financeservice.repository.InvoiceRepository;
import org.example.financeservice.repository.PaymentMethodRepository;
import org.example.financeservice.repository.TaxRateRepository;
import org.example.financeservice.repository.TransactionRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.Instant;

@Service
@RequiredArgsConstructor
public class InvoiceService {

    private static final BigDecimal ONE_HUNDRED = new BigDecimal("100");

    private final InvoiceRepository invoiceRepository;
    private final TaxRateRepository taxRateRepository;
    private final PaymentMethodRepository paymentMethodRepository;
    private final TransactionRepository transactionRepository;
    private final InvoiceMapper invoiceMapper;

    @Transactional
    public void createInvoice(CreateInvoiceRequest request) {
        TaxRate taxRate = taxRateRepository.findById(request.getTaxRateId())
                .orElseThrow(() -> new ResourceNotFoundException("Tax rate with id " + request.getTaxRateId() + " was not found."));

        BigDecimal totalAmount = calculateTotalAmount(request.getSubtotal(), taxRate.getPercentage());

        Invoice invoice = Invoice.builder()
                .bookingId(request.getBookingId())
                .taxRate(taxRate)
                .subtotal(scaleAmount(request.getSubtotal()))
                .totalAmount(totalAmount)
                .status(request.getStatus())
                .build();

        invoiceRepository.save(invoice);
    }

    @Transactional(readOnly = true)
    public InvoiceResponse getInvoiceById(Long id) {
        Invoice invoice = findInvoiceById(id);
        return invoiceMapper.toResponse(invoice);
    }

    @Transactional(readOnly = true)
    public InvoiceTotalResponse getInvoiceTotal(Long id) {
        Invoice invoice = findInvoiceById(id);
        return invoiceMapper.toTotalResponse(invoice);
    }

    @Transactional
    public void registerTransaction(Long invoiceId, RegisterTransactionRequest request) {
        Invoice invoice = findInvoiceById(invoiceId);
        validateInvoiceAcceptsPayment(invoice);

        PaymentMethod paymentMethod = paymentMethodRepository.findById(request.getPaymentMethodId())
                .orElseThrow(() -> new ResourceNotFoundException("Payment method with id " + request.getPaymentMethodId() + " was not found."));

        if (!paymentMethod.isActive()) {
            throw new BadRequestException("Payment method with id " + paymentMethod.getId() + " is not active.");
        }

        BigDecimal requestedAmount = scaleAmount(request.getAmount());
        if (requestedAmount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new BadRequestException("Transaction amount must be greater than zero.");
        }

        BigDecimal paidAmount = transactionRepository.sumAmountsByInvoiceId(invoiceId);
        BigDecimal remainingAmount = invoice.getTotalAmount().subtract(paidAmount);

        if (requestedAmount.compareTo(remainingAmount) > 0) {
            throw new BadRequestException("Transaction amount exceeds the remaining invoice balance.");
        }

        Transaction transaction = Transaction.builder()
                .invoice(invoice)
                .paymentMethod(paymentMethod)
                .amount(requestedAmount)
                .transactionDate(Instant.now())
                .build();

        transactionRepository.save(transaction);

        BigDecimal newPaidAmount = paidAmount.add(requestedAmount);
        if (newPaidAmount.compareTo(invoice.getTotalAmount()) >= 0) {
            invoice.setStatus(InvoiceStatus.PAID);
        } else if (invoice.getStatus() == InvoiceStatus.DRAFT) {
            invoice.setStatus(InvoiceStatus.ISSUED);
        }

        invoiceRepository.save(invoice);
    }

    private Invoice findInvoiceById(Long id) {
        return invoiceRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Invoice with id " + id + " was not found."));
    }

    private void validateInvoiceAcceptsPayment(Invoice invoice) {
        if (invoice.getStatus() == InvoiceStatus.CANCELED) {
            throw new BadRequestException("Canceled invoices cannot receive payments.");
        }

        if (invoice.getStatus() == InvoiceStatus.PAID) {
            throw new BadRequestException("Invoice with id " + invoice.getId() + " is already fully paid.");
        }
    }

    private BigDecimal calculateTotalAmount(BigDecimal subtotal, BigDecimal percentage) {
        BigDecimal scaledSubtotal = scaleAmount(subtotal);
        BigDecimal taxAmount = scaledSubtotal
                .multiply(percentage)
                .divide(ONE_HUNDRED, 2, RoundingMode.HALF_UP);

        return scaleAmount(scaledSubtotal.add(taxAmount));
    }

    private BigDecimal scaleAmount(BigDecimal amount) {
        return amount.setScale(2, RoundingMode.HALF_UP);
    }
}
