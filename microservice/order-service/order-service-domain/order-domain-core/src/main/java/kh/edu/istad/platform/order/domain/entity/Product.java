package kh.edu.istad.platform.order.domain.entity;

import kh.edu.istad.platform.domain.entity.BaseEntity;
import kh.edu.istad.platform.domain.valueobject.Money;
import kh.edu.istad.platform.domain.valueobject.ProductId;

public class Product extends BaseEntity<ProductId> {
    private String name;
    private Money price;

    public Product(ProductId id) { setId(id); }
    public Product(ProductId id, String name, Money price) {
        setId(id); this.name = name; this.price = price;
    }

    public void updateWithConfirmedNameAndPrice(String name, Money price) {
        this.name = name;
        this.price = price;
    }

    public String getName() {
        return name;
    }

    public Money getPrice() {
        return price;
    }
}
