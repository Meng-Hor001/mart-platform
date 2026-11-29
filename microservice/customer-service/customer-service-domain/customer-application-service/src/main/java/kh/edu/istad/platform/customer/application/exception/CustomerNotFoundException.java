package kh.edu.istad.platform.customer.application.exception;

import kh.edu.istad.platform.domain.exception.DomainException;

public class CustomerNotFoundException extends DomainException {
    public CustomerNotFoundException(String message) {
        super(message);
    }
}
