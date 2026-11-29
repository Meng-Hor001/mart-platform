package kh.edu.istad.platform.application.dto;

import java.util.UUID;

public record AddressResponse(
        UUID id,
        String street,
        String city,
        String postalCode,
        boolean isDefault
) {
}
