package kh.edu.istad.platform.order.domain.exception;

import kh.edu.istad.platform.domain.exception.DomainException;

public class OrderDomainException extends DomainException {
    public OrderDomainException(String message) {
        super(message);
    }
}
