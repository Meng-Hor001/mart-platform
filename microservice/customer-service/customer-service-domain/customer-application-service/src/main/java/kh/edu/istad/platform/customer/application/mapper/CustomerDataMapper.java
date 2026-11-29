package kh.edu.istad.platform.customer.application.mapper;

import kh.edu.istad.platform.customer.application.dto.AddressCommand;
import kh.edu.istad.platform.customer.application.dto.AddressResponse;
import kh.edu.istad.platform.customer.application.dto.CustomerResponse;
import kh.edu.istad.platform.customer.application.dto.RegisterCustomerCommand;
import kh.edu.istad.platform.customer.domain.entity.Address;
import kh.edu.istad.platform.customer.domain.entity.Customer;
import kh.edu.istad.platform.customer.domain.valueobject.CustomerName;
import kh.edu.istad.platform.customer.domain.valueobject.Email;
import kh.edu.istad.platform.customer.domain.valueobject.PhoneNumber;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface CustomerDataMapper {
    @Mapping(target = "id",          source = "id.id")
    @Mapping(target = "firstName",   source = "name.firstName")
    @Mapping(target = "lastName",    source = "name.lastName")
    @Mapping(target = "email",       source = "email.value")
    @Mapping(target = "phoneNumber", source = "phoneNumber.value")
    @Mapping(target = "status",      source = "status")
    @Mapping(target = "addresses",   source = "addresses")
    CustomerResponse customerToCustomerResponse(Customer customer);

    @Mapping(target = "id",        source = "id.id")
    @Mapping(target = "isDefault", source = "default")
    AddressResponse addressToAddressResponse(Address address);

    default Customer registerCommandToCustomer(RegisterCustomerCommand command) {
        return Customer.register(
                new CustomerName(command.firstName(), command.lastName()),
                Email.of(command.email()),
                PhoneNumber.of(command.phoneNumber()),
                addressCommandsToAddresses(command.addresses())
        );
    }

    default List<Address> addressCommandsToAddresses(List<AddressCommand> commands) {
        return commands.stream()
                .map(this::addressCommandToAddress)
                .toList();
    }

    default Address addressCommandToAddress(AddressCommand command) {
        return Address.create(
                command.street(),
                command.city(),
                command.postalCode(),
                command.isDefault()
        );
    }
}
