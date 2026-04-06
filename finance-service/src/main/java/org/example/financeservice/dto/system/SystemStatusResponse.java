package org.example.financeservice.dto.system;

import lombok.Builder;
import lombok.Value;

import java.time.Instant;

@Value
@Builder
public class SystemStatusResponse {
    String serviceName;
    String version;
    Instant timestamp;
    String status;
}
