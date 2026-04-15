package org.example.maintenanceservice.dto.integration;

import lombok.Builder;
import lombok.Value;

@Value
@Builder
public class RemoteAddressResponse {
    Long id;
    String city;
    String postalCode;
    String street;
    String country;
}
