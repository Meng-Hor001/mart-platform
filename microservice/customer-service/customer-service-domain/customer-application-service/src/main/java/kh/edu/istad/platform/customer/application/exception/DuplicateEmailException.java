package kh.edu.istad.platform.customer.application.exception;

import kh.edu.istad.platform.domain.exception.DomainException;

public class DuplicateEmailException extends DomainException {
    public DuplicateEmailException(String message) {
        super(message);
    }
}
