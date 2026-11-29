package kh.edu.istad.platform.domain.valueobject;

import kh.edu.istad.platform.domain.exception.DomainException;

import java.util.UUID;

public record CustomerId(UUID id) {
    public CustomerId{
        if (id == null){
            throw new DomainException("CustomerId must not be null");
        }
    }
    public static CustomerId of(UUID id) {
        return new CustomerId(id);
    }
    public static CustomerId generate() {
        return new CustomerId(UUID.randomUUID());
    }
}
