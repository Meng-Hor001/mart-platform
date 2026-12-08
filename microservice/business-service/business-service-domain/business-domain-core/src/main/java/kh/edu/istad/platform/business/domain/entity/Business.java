package kh.edu.istad.platform.business.domain.entity;

import kh.edu.istad.platform.business.domain.exception.BusinessDomainException;
import kh.edu.istad.platform.business.domain.valueobject.BusinessContact;
import kh.edu.istad.platform.business.domain.valueobject.BusinessName;
import kh.edu.istad.platform.domain.entity.AggregateRoot;
import kh.edu.istad.platform.domain.valueobject.BusinessId;
import kh.edu.istad.platform.domain.valueobject.ProductId;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class Business extends AggregateRoot<BusinessId> {
    private final BusinessName name;
    private final BusinessContact contact;
    private boolean active;
    private final List<Product> products;

    private Business(BusinessId id, BusinessName name, BusinessContact contact,
                     boolean active, List<Product> products) {
        if (id == null) throw new BusinessDomainException("businessId must not be null");
        setId(id);
        this.name = requireNonNull(name, "name");
        this.contact = requireNonNull(contact, "contact");
        this.active = active;
        this.products = new ArrayList<>(requireNonNull(products, "products"));
        validateBusiness();
    }

    public static Business register(BusinessName name, BusinessContact contact, List<Product> products) {
        return new Business(BusinessId.generate(), name, contact, true, products);
    }

    public static Business restore(BusinessId id, BusinessName name, BusinessContact contact,
                                   boolean active, List<Product> products) {
        return new Business(id, name, contact, active, products);
    }

    private void validateBusiness() {
        if (products.isEmpty())
            throw new BusinessDomainException("Business must have at least 1 product");
        long distinct = products.stream()
                .map(p -> p.getName().toLowerCase(Locale.ROOT))
                .distinct()
                .count();
        if (distinct != products.size())
            throw new BusinessDomainException("Product names must be unique within a business");
    }

    public void deactivate() {
        if (!active) throw new BusinessDomainException("Business is already inactive");
        active = false;
    }

    public void activate() {
        if (active) throw new BusinessDomainException("Business is already active");
        active = true;
    }

    public Product findProduct(ProductId productId) {
        requireNonNull(productId, "productId");
        return products.stream()
                .filter(p -> p.getId().equals(productId))
                .findFirst()
                .orElseThrow(() -> new BusinessDomainException(
                        "Product " + productId.id() + " does not belong to this business"));
    }

    private static <T> T requireNonNull(T value, String field) {
        if (value == null) throw new BusinessDomainException(field + " must not be null");
        return value;
    }

    public BusinessName getName() {
        return name;
    }

    public BusinessContact getContact() {
        return contact;
    }

    public boolean isActive() {
        return active;
    }

    public List<Product> getProducts() {
        return List.copyOf(products);
    }
}
