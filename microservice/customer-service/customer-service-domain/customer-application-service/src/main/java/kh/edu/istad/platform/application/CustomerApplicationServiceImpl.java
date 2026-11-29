package kh.edu.istad.platform.application;

import kh.edu.istad.platform.application.dto.CustomerResponse;
import kh.edu.istad.platform.application.dto.PageResult;
import kh.edu.istad.platform.application.dto.RegisterCustomerCommand;
import kh.edu.istad.platform.application.handler.CustomerQueryHandler;
import kh.edu.istad.platform.application.handler.CustomerRegisterCommandHandler;
import kh.edu.istad.platform.application.mapper.CustomerDataMapper;
import kh.edu.istad.platform.application.port.in.CustomerApplicationService;
import kh.edu.istad.platform.application.port.out.CustomerRepository;
import kh.edu.istad.platform.customer.domain.valueobject.CustomerStatus;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;

import java.util.UUID;

@Validated
@Service
@RequiredArgsConstructor
public class CustomerApplicationServiceImpl implements CustomerApplicationService {
    private final CustomerRegisterCommandHandler customerRegisterCommandHandler;
    private final CustomerQueryHandler customerQueryHandler;
    private final CustomerRepository customerRepository;

    @Override
    public CustomerResponse registerCustomer(RegisterCustomerCommand command) {
        return customerRegisterCommandHandler.registerCustomer(command);
    }

    @Override
    public CustomerResponse getCustomerById(UUID customerId) {
        return customerQueryHandler.getCustomerById(customerId);
    }

    @Transactional(readOnly = true)
    @Override
    public PageResult<CustomerResponse> getAllCustomers(CustomerStatus status, int page, int size) {
        return customerQueryHandler.getAllCustomers(status, page, size);
    }
}
