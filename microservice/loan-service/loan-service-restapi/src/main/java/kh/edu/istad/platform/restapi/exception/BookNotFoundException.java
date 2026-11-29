package kh.edu.istad.platform.restapi.exception;

import kh.edu.istad.platform.domain.exception.NotFoundException;

public class BookNotFoundException extends NotFoundException {
    public BookNotFoundException(String message) {
        super(message);
    }
}
