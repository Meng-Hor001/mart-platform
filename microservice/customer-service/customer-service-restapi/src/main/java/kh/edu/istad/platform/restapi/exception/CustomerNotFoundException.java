package kh.edu.istad.platform.restapi.exception;

import kh.edu.istad.platform.domain.exception.NotFoundException;

public class CustomerNotFoundException extends NotFoundException {
    public CustomerNotFoundException(String message) {
        super(message);
    }
}
