package kh.edu.istad.platform.customer.application.handler;

import kh.edu.istad.platform.customer.application.dto.CustomerResponse;
import kh.edu.istad.platform.customer.application.exception.CustomerNotFoundException;
import kh.edu.istad.platform.customer.application.mapper.CustomerDataMapper;
import kh.edu.istad.platform.customer.application.port.out.CustomerRepository;
import kh.edu.istad.platform.domain.valueobject.CustomerId;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Component
@RequiredArgsConstructor
public class CustomerQueryHandler {
    private final CustomerRepository customerRepository;
    private final CustomerDataMapper customerDataMapper;

    @Transactional
    public CustomerResponse getCustomerById(UUID customerId){
        return customerRepository.findById(CustomerId.of(customerId))
                .map(customerDataMapper::customerToCustomerResponse)
                .orElseThrow(()-> new CustomerNotFoundException("Customer " + customerId + "not found"));
    }
}
