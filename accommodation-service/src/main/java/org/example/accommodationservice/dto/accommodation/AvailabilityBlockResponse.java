package org.example.accommodationservice.dto.accommodation;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Value;

import java.time.LocalDate;

@Value
@Builder
@Schema(description = "Prikaz blokiranog intervala dostupnosti.")
public class AvailabilityBlockResponse {

    @Schema(description = "Identifikator blokade.", example = "1")
    Long id;

    @Schema(description = "Identifikator jedinice.", example = "1")
    Long unitId;

    @Schema(description = "Početak blokade.", example = "2026-07-10")
    LocalDate blockedFrom;

    @Schema(description = "Kraj blokade.", example = "2026-07-14")
    LocalDate blockedTo;

    @Schema(description = "Razlog blokade.", example = "Redovno odrzavanje")
    String reason;
}
