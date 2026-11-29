package kh.edu.istad.platform.persistence.mapper;

import kh.edu.istad.platform.customer.domain.entity.Address;
import kh.edu.istad.platform.customer.domain.entity.Customer;
import kh.edu.istad.platform.customer.domain.valueobject.*;
import kh.edu.istad.platform.domain.valueobject.CustomerId;
import kh.edu.istad.platform.persistence.entity.AddressEntity;
import kh.edu.istad.platform.persistence.entity.CustomerEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface CustomerPersistenceMapper {
    @Mapping(target = "id",          source = "id.id")
    @Mapping(target = "firstName",   source = "name.firstName")
    @Mapping(target = "lastName",    source = "name.lastName")
    @Mapping(target = "email",       source = "email.value")
    @Mapping(target = "phoneNumber", source = "phoneNumber.value")
    @Mapping(target = "status",      source = "status")
    @Mapping(target = "addresses",   source = "addresses")
    @Mapping(target = "createdAt",   ignore = true)
    CustomerEntity customerToCustomerEntity(Customer customer);

    @Mapping(target = "id", source = "id.id")
    AddressEntity addressToAddressEntity(Address address);

    default Customer customerEntityToCustomer(CustomerEntity entity) {
        return Customer.restore(
                CustomerId.of(entity.getId()),
                new CustomerName(entity.getFirstName(), entity.getLastName()),
                Email.of(entity.getEmail()),
                PhoneNumber.of(entity.getPhoneNumber()),
                CustomerStatus.valueOf(entity.getStatus()),
                addressEntitiesToAddresses(entity.getAddresses())
        );
    }

    default List<Address> addressEntitiesToAddresses(List<AddressEntity> entities) {
        return entities.stream()
                .map(this::addressEntityToAddress)
                .toList();
    }

    default Address addressEntityToAddress(AddressEntity entity) {
        return Address.restore(
                AddressId.of(entity.getId()),
                entity.getStreet(),
                entity.getCity(),
                entity.getPostalCode(),
                entity.isDefault()
        );
    }
}
