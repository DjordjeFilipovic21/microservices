package org.example.financeservice.dto.finance;

import lombok.Builder;
import lombok.Value;

import java.math.BigDecimal;

@Value
@Builder
public class InvoiceTotalResponse {
    Long invoiceId;
    BigDecimal subtotal;
    BigDecimal totalAmount;
}
