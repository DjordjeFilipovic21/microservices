package org.example.financeservice.dto.finance;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;
import lombok.Builder;
import lombok.Value;
import org.example.financeservice.entity.enums.InvoiceStatus;

import java.math.BigDecimal;

@Value
@Builder
public class CreateInvoiceRequest {
    @NotNull
    Long bookingId;

    @NotNull
    Long taxRateId;

    @NotNull
    @DecimalMin("0.0")
    BigDecimal subtotal;

    @NotNull
    InvoiceStatus status;
}
