package kh.edu.istad.platform.application.exception;

import kh.edu.istad.platform.domain.exception.DomainException;
import kh.edu.istad.platform.domain.exception.NotFoundException;

public class DuplicateEmailException extends NotFoundException {
	public DuplicateEmailException(String message) {
		super(message);
	}

}
