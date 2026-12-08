package kh.edu.istad.platform.domain.valueobject;

import kh.edu.istad.platform.domain.exception.DomainException;

import java.util.UUID;

public record OrderId (UUID id){
    public OrderId{
        if (id == null){
            throw new DomainException("OrderId must not be null");
        }
    }
    public static OrderId of(UUID id) {
        return new OrderId(id);
    }
    public static OrderId generate() {
        return new OrderId(UUID.randomUUID());
    }
}
