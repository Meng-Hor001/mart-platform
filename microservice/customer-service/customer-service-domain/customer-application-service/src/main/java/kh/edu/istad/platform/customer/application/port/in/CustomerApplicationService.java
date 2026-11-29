package kh.edu.istad.platform.customer.application.port.in;

import jakarta.validation.Valid;
import kh.edu.istad.platform.customer.application.dto.CustomerResponse;
import kh.edu.istad.platform.customer.application.dto.RegisterCustomerCommand;

import java.util.UUID;

public interface CustomerApplicationService {
    CustomerResponse registerCustomer(@Valid RegisterCustomerCommand command);

    CustomerResponse getCustomerById(UUID customerId);
}
