package kh.edu.istad.platform.restapi.exception;

import kh.edu.istad.platform.domain.exception.NotFoundException;

public class MemberNotFoundException extends NotFoundException {
    public MemberNotFoundException(String message) {
        super(message);
    }
}
