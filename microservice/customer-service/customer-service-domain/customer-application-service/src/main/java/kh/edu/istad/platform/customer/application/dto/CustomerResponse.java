package kh.edu.istad.platform.customer.application.dto;

import java.util.List;
import java.util.UUID;

public record CustomerResponse(
        UUID id,
        String firstName,
        String lastName,
        String email,
        String status,
        List<AddressResponse> addresses
) {
}
