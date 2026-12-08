package kh.edu.istad.platform.business.application.exception;

import kh.edu.istad.platform.domain.exception.ConflictException;

public class DuplicateLegalNameException extends ConflictException {
    public DuplicateLegalNameException(String message) {
        super(message);
    }
}
