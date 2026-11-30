package kh.edu.istad.platform.domain.valueobject;

import kh.edu.istad.platform.domain.exception.DomainException;

import java.util.UUID;

public record BusinessId(UUID id) {
    public BusinessId {
        if(id == null) {
            throw new DomainException("BusinessId must not be null");
        }
    }
    public static BusinessId of(UUID id) {
        return new BusinessId(id);
    }
    public static BusinessId generate() {
        return new BusinessId(UUID.randomUUID());
    }
}
