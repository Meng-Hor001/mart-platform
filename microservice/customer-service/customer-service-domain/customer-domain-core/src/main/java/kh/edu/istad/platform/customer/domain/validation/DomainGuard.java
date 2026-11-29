package kh.edu.istad.platform.customer.domain.validation;

import kh.edu.istad.platform.customer.domain.exception.CustomerDomainException;

public final class DomainGuard {

    private DomainGuard() {
    }

    public static String requireText(String value, String field, int max) {
        if (value == null || value.isBlank())
            throw new CustomerDomainException(field + " must not be blank");
        String trimmed = value.trim();
        if (trimmed.length() > max)
            throw new CustomerDomainException(field + " must be at most " + max + " characters");
        return trimmed;
    }

    public static String requireFormat(String value, String field, String regex) {
        if (!value.matches(regex))
            throw new CustomerDomainException(field + " has invalid format");
        return value;
    }
}
