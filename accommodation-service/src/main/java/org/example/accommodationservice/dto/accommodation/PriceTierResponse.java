package org.example.accommodationservice.dto.accommodation;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Value;

import java.math.BigDecimal;
import java.time.LocalDate;

@Value
@Builder
@Schema(description = "Prikaz sezonskog cenovnog intervala.")
public class PriceTierResponse {

    @Schema(description = "Identifikator intervala.", example = "1")
    Long id;

    @Schema(description = "Identifikator jedinice.", example = "1")
    Long unitId;

    @Schema(description = "Početni datum.", example = "2026-07-01")
    LocalDate startDate;

    @Schema(description = "Krajnji datum.", example = "2026-07-31")
    LocalDate endDate;

    @Schema(description = "Multiplikator cene.", example = "1.50")
    BigDecimal multiplier;
}
