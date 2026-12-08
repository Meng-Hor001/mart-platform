package kh.edu.istad.platform.business.domain.valueobject;

import java.util.Locale;

import static kh.edu.istad.platform.business.domain.validation.DomainGuard.requireFormat;
import static kh.edu.istad.platform.business.domain.validation.DomainGuard.requireText;

public record BusinessContact(
        String email,
        String phoneNumber
) {
    public BusinessContact {
        email = requireText(email, "email", 100).toLowerCase(Locale.ROOT);
        email = requireFormat(email, "email", "^[a-z0-9._%+-]+@[a-z0-9.-]+\\.[a-z]{2,}$");

        phoneNumber = requireText(phoneNumber, "phoneNumber", 20).replaceAll("[\\s-]", "");
        if (phoneNumber.startsWith("+855")) phoneNumber = "0" + phoneNumber.substring(4);
        else if (phoneNumber.startsWith("855")) phoneNumber = "0" + phoneNumber.substring(3);
        phoneNumber = requireFormat(phoneNumber, "phoneNumber", "^0[1-9]\\d{7,8}$");
    }
}
