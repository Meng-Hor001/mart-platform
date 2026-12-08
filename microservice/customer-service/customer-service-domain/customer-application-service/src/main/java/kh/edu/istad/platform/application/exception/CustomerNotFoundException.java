package kh.edu.istad.platform.application.exception;

import kh.edu.istad.platform.domain.exception.DomainException;
import kh.edu.istad.platform.domain.exception.NotFoundException;

public class CustomerNotFoundException extends NotFoundException {
    public CustomerNotFoundException(String message) {
        super(message);
    }

}
