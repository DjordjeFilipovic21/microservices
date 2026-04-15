package org.example.accommodationservice.dto.accommodation;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
@Schema(description = "Zahtev za blokiranje intervala u kalendaru dostupnosti.")
public class CreateAvailabilityBlockRequest {

    @NotNull
    @Schema(description = "Identifikator jedinice.", example = "1")
    private Long unitId;

    @NotNull
    @FutureOrPresent
    @Schema(description = "Početak blokade.", example = "2026-07-10")
    private LocalDate blockedFrom;

    @NotNull
    @FutureOrPresent
    @Schema(description = "Kraj blokade.", example = "2026-07-14")
    private LocalDate blockedTo;

    @NotBlank
    @Size(max = 255)
    @Schema(description = "Razlog blokade.", example = "Redovno odrzavanje")
    private String reason;
}
