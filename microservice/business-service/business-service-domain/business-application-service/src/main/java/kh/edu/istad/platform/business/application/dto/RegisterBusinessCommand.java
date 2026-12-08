package kh.edu.istad.platform.business.application.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.*;

import java.math.BigDecimal;
import java.util.List;
import java.util.Locale;
import java.util.Objects;

public record RegisterBusinessCommand(
        @NotBlank
        @Size(max = 100)
        String legalName,

        @NotBlank
        @Size(max = 100)
        String displayName,

        @NotBlank
        @Email
        @Size(max = 100)
        String email,

        @NotBlank
        @Pattern(regexp = "^(\\+855|855|0)[\\s-]?[1-9][0-9\\s-]{7,11}$",
                message = "must be a valid Cambodian phone number")
        String phoneNumber,

        @NotEmpty
        @Size(max = 50)
        List<@Valid @NotNull ProductCommand> products
) {
        @AssertTrue(message = "product names must be unique")
        public boolean isProductNamesUnique() {
                if (products == null) return true;
                List<String> names = products.stream()
                        .filter(Objects::nonNull)
                        .map(ProductCommand::name)
                        .filter(Objects::nonNull)
                        .map(n -> n.trim().toLowerCase(Locale.ROOT))
                        .toList();
                return names.size() == names.stream().distinct().count();
        }
}
