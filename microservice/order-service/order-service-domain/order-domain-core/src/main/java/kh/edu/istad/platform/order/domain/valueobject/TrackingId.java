package kh.edu.istad.platform.order.domain.valueobject;

import kh.edu.istad.platform.domain.exception.OrderDomainException;

import java.util.UUID;

public record TrackingId(UUID id) {
    public TrackingId{
        if (id == null){
            throw new OrderDomainException("OrderId must not be null");
        }
    }
    public static TrackingId generate(){
        return new TrackingId(UUID.randomUUID());
    }

    public static TrackingId of(UUID id){
        return new TrackingId(id);
    }
}
