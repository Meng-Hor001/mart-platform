package kh.edu.istad.platform.customer.domain.valueobject;

import java.util.Locale;

import static kh.edu.istad.platform.customer.domain.validation.DomainGuard.requireFormat;
import static kh.edu.istad.platform.customer.domain.validation.DomainGuard.requireText;

public record Email(String value) {

    public Email {
        value = requireText(value, "email", 100).toLowerCase(Locale.ROOT);
        value = requireFormat(value, "email", "^[a-z0-9._%+-]+@[a-z0-9.-]+\\.[a-z]{2,}$");
    }

    public static Email of(String value) {
        return new Email(value);
    }
}
