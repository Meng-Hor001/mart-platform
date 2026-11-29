package kh.edu.istad.platform.customer.domain.entity;

import kh.edu.istad.platform.customer.domain.exception.CustomerDomainException;
import kh.edu.istad.platform.customer.domain.valueobject.AddressId;
import kh.edu.istad.platform.domain.entity.BaseEntity;

import static kh.edu.istad.platform.customer.domain.validation.DomainGuard.requireText;

public class Address extends BaseEntity<AddressId> {

    private final String street;
    private final String city;
    private final String postalCode;
    private boolean isDefault;

    private Address(AddressId id, String street, String city, String postalCode, boolean isDefault) {
        if (id == null)
            throw new CustomerDomainException("addressId must not be null");
        setId(id);
        this.street = requireText(street, "street", 100);
        this.city = requireText(city, "city", 50);
        this.postalCode = requireText(postalCode, "postalCode", 10);
        this.isDefault = isDefault;
    }

    public static Address create(String street, String city, String postalCode, boolean isDefault) {
        return new Address(AddressId.generate(), street, city, postalCode, isDefault);
    }

    public static Address restore(AddressId id, String street, String city, String postalCode, boolean isDefault) {
        return new Address(id, street, city, postalCode, isDefault);
    }

    void markDefault() {
        this.isDefault = true;
    }

    void unmarkDefault() {
        this.isDefault = false;
    }

    public String getStreet() {
        return street;
    }

    public String getCity() {
        return city;
    }

    public String getPostalCode() {
        return postalCode;
    }

    public boolean isDefault() {
        return isDefault;
    }
}
