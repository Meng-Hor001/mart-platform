package kh.edu.istad.platform.business.domain.entity;

import kh.edu.istad.platform.business.domain.exception.BusinessDomainException;
import kh.edu.istad.platform.domain.entity.BaseEntity;
import kh.edu.istad.platform.domain.valueobject.Money;
import kh.edu.istad.platform.domain.valueobject.ProductId;

import static kh.edu.istad.platform.business.domain.validation.DomainGuard.requireText;

public class Product extends BaseEntity<ProductId> {
    private final String name;
    private final Money price;
    private final int quantity;
    private boolean available;

    private Product(ProductId id, String name, Money price, int quantity, boolean available) {
        if (id == null) throw new BusinessDomainException("productId must not be null");
        if (price == null || !price.isGreaterThanZero())
            throw new BusinessDomainException("product price must be greater than 0");
        if (quantity < 0)
            throw new BusinessDomainException("product quantity must not be negative");
        setId(id);
        this.name = requireText(name, "productName", 100);
        this.price = price;
        this.quantity = quantity;
        this.available = available;
    }

    public static Product create(String name, Money price, int quantity) {
        return new Product(ProductId.generate(), name, price, quantity, quantity > 0);
    }

    public static Product restore(ProductId id, String name, Money price, int quantity, boolean available) {
        return new Product(id, name, price, quantity, available);
    }

    public void markUnavailable() {
        this.available = false;
    }

    public String getName() {
        return name;
    }

    public Money getPrice() {
        return price;
    }

    public int getQuantity() {
        return quantity;
    }

    public boolean isAvailable() {
        return available;
    }
}
