package kh.edu.istad.platform.customer.application.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record AddressCommand(
        @NotBlank
        @Size(max = 100)
        String street,

        @NotBlank
        @Size(max = 50)
        String city,

        @NotBlank
        @Size(max = 10)
        String postalCode,

        boolean isDefault
) {
}
