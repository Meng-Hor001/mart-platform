package kh.edu.istad.platform.customer.application;

import kh.edu.istad.platform.customer.application.dto.CustomerResponse;
import kh.edu.istad.platform.customer.application.dto.RegisterCustomerCommand;
import kh.edu.istad.platform.customer.application.handler.CustomerQueryHandler;
import kh.edu.istad.platform.customer.application.handler.CustomerRegisterCommandHandler;
import kh.edu.istad.platform.customer.application.port.in.CustomerApplicationService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import java.util.UUID;

@Validated
@Service
@RequiredArgsConstructor
public class CustomerApplicationServiceImpl implements CustomerApplicationService {
    private final CustomerRegisterCommandHandler customerRegisterCommandHandler;
    private final CustomerQueryHandler customerQueryHandler;
    @Override
    public CustomerResponse registerCustomer(RegisterCustomerCommand command) {
        return customerRegisterCommandHandler.registerCustomer(command);
    }

    @Override
    public CustomerResponse getCustomerById(UUID customerId) {
        return customerQueryHandler.getCustomerById(customerId);
    }
}
