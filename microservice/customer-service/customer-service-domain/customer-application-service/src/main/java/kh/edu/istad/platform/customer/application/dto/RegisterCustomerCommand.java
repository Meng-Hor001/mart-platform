package kh.edu.istad.platform.customer.application.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.AssertTrue;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

import java.util.List;
import java.util.Objects;

public record RegisterCustomerCommand(
        @NotBlank
        @Size(max = 50)
        @Pattern(regexp = "^[\\p{L} '-]+$", message = "must contain letters only")
        String firstName,

        @NotBlank
        @Size(max = 50)
        @Pattern(regexp = "^[\\p{L} '-]+$", message = "must contain letters only")
        String lastName,

        @NotBlank
        @Email
        @Size(max = 100)
        String email,

        @NotBlank
        @Pattern(regexp = "^(\\+855|855|0)[\\s-]?[1-9][0-9\\s-]{7,11}$",
                message = "must be a valid Cambodian phone number")
        String phoneNumber,

        @NotEmpty
        @Size(max = 5)
        List<@Valid @NotNull AddressCommand> addresses
) {

    @AssertTrue(message = "exactly one address must be default")
    public boolean isExactlyOneDefaultAddress() {
        if (addresses == null) return true;
        return addresses.stream()
                .filter(Objects::nonNull)
                .filter(AddressCommand::isDefault)
                .count() == 1;
    }
}
