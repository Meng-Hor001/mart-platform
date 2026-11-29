package kh.edu.istad.platform.application.port.in;

import jakarta.validation.Valid;
import kh.edu.istad.platform.application.dto.CustomerResponse;
import kh.edu.istad.platform.application.dto.PageResult;
import kh.edu.istad.platform.application.dto.RegisterCustomerCommand;
import kh.edu.istad.platform.customer.domain.valueobject.CustomerStatus;

import java.util.UUID;

public interface CustomerApplicationService {
    CustomerResponse registerCustomer(@Valid RegisterCustomerCommand command);

    CustomerResponse getCustomerById(UUID customerId);

    PageResult<CustomerResponse> getAllCustomers(CustomerStatus status, int page, int size);
}
