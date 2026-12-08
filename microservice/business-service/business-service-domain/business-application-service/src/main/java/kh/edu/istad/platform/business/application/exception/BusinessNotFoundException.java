package kh.edu.istad.platform.business.application.exception;

import kh.edu.istad.platform.domain.exception.NotFoundException;

public class BusinessNotFoundException extends NotFoundException {

    public BusinessNotFoundException(String message) {
        super(message);
    }
}
