package kh.edu.istad.platform.restapi.exception;

import kh.edu.istad.platform.domain.exception.ConflictException;

public class DuplicateEmailException extends ConflictException {
    public DuplicateEmailException(String message) {
        super(message);
    }
}
