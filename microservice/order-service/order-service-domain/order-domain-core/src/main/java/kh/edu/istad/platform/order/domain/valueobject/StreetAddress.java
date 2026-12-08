package kh.edu.istad.platform.order.domain.valueobject;

import kh.edu.istad.platform.order.domain.exception.OrderDomainException;

import java.util.UUID;

public record StreetAddress(
        UUID id,
        String street,
        String postalCode,
        String city
) {
    public StreetAddress {
        if (isBlank(street) || isBlank(postalCode) || isBlank(city))
            throw new OrderDomainException("Address street/postalCode/city must not be blank");
    }
    private static boolean isBlank(String s) { return s == null || s.isBlank(); }
}
