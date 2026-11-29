package kh.edu.istad.platform.customer.application.handler;

import kh.edu.istad.platform.customer.application.dto.CustomerResponse;
import kh.edu.istad.platform.customer.application.dto.RegisterCustomerCommand;
import kh.edu.istad.platform.customer.application.exception.DuplicateEmailException;
import kh.edu.istad.platform.customer.application.mapper.CustomerDataMapper;
import kh.edu.istad.platform.customer.application.port.out.CustomerRepository;
import kh.edu.istad.platform.customer.domain.entity.Customer;
import kh.edu.istad.platform.customer.domain.valueobject.Email;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Component
@RequiredArgsConstructor
public class CustomerRegisterCommandHandler {
    private final CustomerRepository customerRepository;
    private final CustomerDataMapper customerDataMapper;

    @Transactional
    public CustomerResponse registerCustomer(RegisterCustomerCommand command) {

        Email email = Email.of(command.email());
        if (customerRepository.existsByEmail(email))
            throw new DuplicateEmailException("Email " + email.value() + " is already registered");

        Customer customer = customerDataMapper.registerCommandToCustomer(command);

        Customer saved = customerRepository.save(customer);

        return customerDataMapper.customerToCustomerResponse(saved);
    }

}
