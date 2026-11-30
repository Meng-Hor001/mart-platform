package kh.edu.istad.platform.domain.valueobject;

import kh.edu.istad.platform.domain.exception.DomainException;

import java.util.UUID;

public record ProductId(UUID id) {
    public ProductId {
        if (id == null) {
            throw new DomainException("ProductId must not be null");
        }
    }
    public static ProductId of(UUID id){
        return new ProductId(id);
    }
    public static ProductId generate(){
        return new ProductId(UUID.randomUUID());
    }
}
