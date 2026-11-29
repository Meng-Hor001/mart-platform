package kh.edu.istad.platform.customer.domain.entity;

import kh.edu.istad.platform.customer.domain.exception.CustomerDomainException;
import kh.edu.istad.platform.customer.domain.valueobject.AddressId;
import kh.edu.istad.platform.customer.domain.valueobject.CustomerName;
import kh.edu.istad.platform.customer.domain.valueobject.CustomerStatus;
import kh.edu.istad.platform.customer.domain.valueobject.Email;
import kh.edu.istad.platform.customer.domain.valueobject.PhoneNumber;
import kh.edu.istad.platform.domain.entity.AggregateRoot;
import kh.edu.istad.platform.domain.valueobject.CustomerId;

import java.util.ArrayList;
import java.util.List;

public class Customer extends AggregateRoot<CustomerId> {

    private CustomerName name;
    private Email email;
    private PhoneNumber phoneNumber;
    private CustomerStatus status;
    private final List<Address> addresses;

    private Customer(CustomerId id,
                     CustomerName name,
                     Email email,
                     PhoneNumber phoneNumber,
                     CustomerStatus status,
                     List<Address> addresses) {
        if (id == null)
            throw new CustomerDomainException("customerId must not be null");
        if (status == null)
            throw new CustomerDomainException("status must not be null");
        setId(id);
        this.name = requireNonNull(name, "name");
        this.email = requireNonNull(email, "email");
        this.phoneNumber = requireNonNull(phoneNumber, "phoneNumber");
        this.status = status;
        this.addresses = new ArrayList<>(requireNonNull(addresses, "addresses"));
        validateAddresses();
    }

    public static Customer register(CustomerName name,
                                    Email email,
                                    PhoneNumber phoneNumber,
                                    List<Address> addresses) {
        return new Customer(CustomerId.generate(), name, email, phoneNumber,
                CustomerStatus.ACTIVE, addresses);
    }

    public static Customer restore(CustomerId id,
                                   CustomerName name,
                                   Email email,
                                   PhoneNumber phoneNumber,
                                   CustomerStatus status,
                                   List<Address> addresses) {
        return new Customer(id, name, email, phoneNumber, status, addresses);
    }

    public void updateProfile(CustomerName name, Email email, PhoneNumber phoneNumber) {
        this.name = requireNonNull(name, "name");
        this.email = requireNonNull(email, "email");
        this.phoneNumber = requireNonNull(phoneNumber, "phoneNumber");
    }

    public void suspend() {
        if (status != CustomerStatus.ACTIVE)
            throw new CustomerDomainException("Customer is not ACTIVE, cannot suspend");
        status = CustomerStatus.SUSPENDED;
    }

    public void activate() {
        if (status != CustomerStatus.SUSPENDED)
            throw new CustomerDomainException("Customer is not SUSPENDED, cannot activate");
        status = CustomerStatus.ACTIVE;
    }

    public boolean canOrder() {
        return status == CustomerStatus.ACTIVE;
    }

    public void addAddress(Address address) {
        requireNonNull(address, "address");
        if (addresses.size() >= 5)
            throw new CustomerDomainException("Customer can have at most 5 addresses");
        if (address.isDefault())
            addresses.forEach(Address::unmarkDefault);
        addresses.add(address);
        validateAddresses();
    }

    public void removeAddress(AddressId addressId) {
        Address address = findAddress(addressId);
        if (addresses.size() == 1)
            throw new CustomerDomainException("Cannot remove the last address");
        addresses.remove(address);
        if (address.isDefault())
            addresses.getFirst().markDefault();
    }

    public void setDefaultAddress(AddressId addressId) {
        Address address = findAddress(addressId);
        addresses.forEach(Address::unmarkDefault);
        address.markDefault();
    }

    public Address getDefaultAddress() {
        return addresses.stream()
                .filter(Address::isDefault)
                .findFirst()
                .orElseThrow(() -> new CustomerDomainException("Customer has no default address"));
    }

    private void validateAddresses() {
        if (addresses.isEmpty())
            throw new CustomerDomainException("Customer must have at least 1 address");
        if (addresses.size() > 5)
            throw new CustomerDomainException("Customer can have at most 5 addresses");
        long defaults = addresses.stream().filter(Address::isDefault).count();
        if (defaults != 1)
            throw new CustomerDomainException("Customer must have exactly one default address");
    }

    private Address findAddress(AddressId addressId) {
        requireNonNull(addressId, "addressId");
        return addresses.stream()
                .filter(a -> a.getId().equals(addressId))
                .findFirst()
                .orElseThrow(() -> new CustomerDomainException("Address " + addressId.id() + " not found"));
    }

    private static <T> T requireNonNull(T value, String field) {
        if (value == null)
            throw new CustomerDomainException(field + " must not be null");
        return value;
    }

    public CustomerName getName() {
        return name;
    }

    public Email getEmail() {
        return email;
    }

    public PhoneNumber getPhoneNumber() {
        return phoneNumber;
    }

    public CustomerStatus getStatus() {
        return status;
    }

    public List<Address> getAddresses() {
        return List.copyOf(addresses);
    }
}
