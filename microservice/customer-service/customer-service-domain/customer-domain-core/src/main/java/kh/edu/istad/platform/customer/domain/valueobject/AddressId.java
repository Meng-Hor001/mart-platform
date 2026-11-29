package kh.edu.istad.platform.customer.domain.valueobject;

import kh.edu.istad.platform.customer.domain.exception.CustomerDomainException;

import java.util.UUID;

public record AddressId(UUID id) {
    public AddressId {
        if (id == null){
            throw new CustomerDomainException("AddressId must not be null");
        }
    }
    public static AddressId of(UUID id) {
        return new AddressId(id);
    }
    public static AddressId generate(){
        return new AddressId(UUID.randomUUID());
    }
}
