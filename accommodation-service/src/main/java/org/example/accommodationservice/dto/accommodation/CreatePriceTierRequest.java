package org.example.accommodationservice.dto.accommodation;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDate;

@Getter
@Setter
@Schema(description = "Zahtev za kreiranje sezonskog cenovnog intervala.")
public class CreatePriceTierRequest {

    @NotNull
    @Schema(description = "Identifikator jedinice.", example = "1")
    private Long unitId;

    @NotNull
    @FutureOrPresent
    @Schema(description = "Početak sezonskog perioda.", example = "2026-07-01")
    private LocalDate startDate;

    @NotNull
    @FutureOrPresent
    @Schema(description = "Kraj sezonskog perioda.", example = "2026-07-31")
    private LocalDate endDate;

    @NotNull
    @DecimalMin(value = "0.01")
    @Schema(description = "Multiplikator cene za dati period.", example = "1.50")
    private BigDecimal multiplier;
}
