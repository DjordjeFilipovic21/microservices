package org.example.financeservice.dto.finance;

import lombok.Builder;
import lombok.Value;
import org.example.financeservice.entity.enums.InvoiceStatus;

import java.math.BigDecimal;

@Value
@Builder
public class InvoiceResponse {
    Long id;
    Long bookingId;
    Long taxRateId;
    BigDecimal subtotal;
    BigDecimal totalAmount;
    InvoiceStatus status;
}
