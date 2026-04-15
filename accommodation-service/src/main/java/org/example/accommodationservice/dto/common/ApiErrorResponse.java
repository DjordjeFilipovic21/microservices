package org.example.accommodationservice.dto.common;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Value;

import java.time.Instant;
import java.util.List;

@Value
@Builder
@Schema(description = "Standardizovan prikaz greške za accommodation servis.")
public class ApiErrorResponse {

    @Schema(description = "Vreme kada je greška nastala.", example = "2026-04-14T12:30:00Z")
    Instant timestamp;

    @Schema(description = "HTTP status kod.", example = "400")
    int status;

    @Schema(description = "Naziv HTTP greške.", example = "Bad Request")
    String error;

    @Schema(description = "Glavna poruka greške.", example = "Blocked interval overlaps with an existing calendar entry.")
    String message;

    @Schema(description = "Putanja zahteva.", example = "/api/v1/availability-blocks")
    String path;

    @Schema(description = "Lista validacionih grešaka.")
    List<String> validationErrors;
}
