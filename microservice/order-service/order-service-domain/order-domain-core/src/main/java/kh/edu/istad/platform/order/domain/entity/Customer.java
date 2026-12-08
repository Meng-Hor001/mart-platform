package kh.edu.istad.platform.order.domain.entity;

import kh.edu.istad.platform.domain.entity.AggregateRoot;
import kh.edu.istad.platform.domain.valueobject.CustomerId;

public class Customer extends AggregateRoot<CustomerId> {
    private final boolean active;

    public Customer(CustomerId id, boolean active) {
        setId(id);
        this.active = active;
    }

    public boolean isActive() {
        return active;
    }
}
