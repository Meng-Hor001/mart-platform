package kh.edu.istad.platform.customer.domain.valueobject;

import static kh.edu.istad.platform.customer.domain.validation.DomainGuard.requireFormat;
import static kh.edu.istad.platform.customer.domain.validation.DomainGuard.requireText;

public record PhoneNumber(String value) {

    public PhoneNumber {
        value = requireText(value, "phoneNumber", 20).replaceAll("[\\s-]", "");
        if (value.startsWith("+855")) value = "0" + value.substring(4);
        else if (value.startsWith("855")) value = "0" + value.substring(3);
        value = requireFormat(value, "phoneNumber", "^0[1-9]\\d{7,8}$");
    }

    public static PhoneNumber of(String value) {
        return new PhoneNumber(value);
    }

    public String international() {
        return "+855" + value.substring(1);
    }
}
