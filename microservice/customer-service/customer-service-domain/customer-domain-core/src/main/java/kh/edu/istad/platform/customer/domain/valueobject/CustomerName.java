package kh.edu.istad.platform.customer.domain.valueobject;

import static kh.edu.istad.platform.customer.domain.validation.DomainGuard.requireText;

public record CustomerName(
        String firstName,
        String lastName
) {

    public CustomerName {
        firstName = requireText(firstName, "firstName", 50);
        lastName  = requireText(lastName, "lastName", 50);
    }

    public String fullName() {
        return firstName + " " + lastName;
    }
}
