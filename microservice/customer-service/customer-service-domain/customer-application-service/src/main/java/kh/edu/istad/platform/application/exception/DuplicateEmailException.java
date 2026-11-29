package kh.edu.istad.platform.application.exception;

import kh.edu.istad.platform.domain.exception.DomainException;

public class DuplicateEmailException extends DomainException {
    public DuplicateEmailException(String message) {
        super(message);
    }
}
