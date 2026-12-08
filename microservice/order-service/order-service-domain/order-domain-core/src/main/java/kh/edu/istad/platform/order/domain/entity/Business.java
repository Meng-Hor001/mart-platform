package kh.edu.istad.platform.order.domain.entity;

import kh.edu.istad.platform.domain.entity.AggregateRoot;
import kh.edu.istad.platform.domain.valueobject.BusinessId;

import java.util.List;

public class Business extends AggregateRoot<BusinessId> {
    private final List<Product> products;
    private final boolean active;

    public Business(BusinessId id, List<Product> products, boolean active) {
        setId(id);
        this.products = products == null ? List.of() : List.copyOf(products);
        this.active = active;
    }

    public List<Product> getProducts() {
        return products;
    }

    public boolean isActive() {
        return active;
    }
}
