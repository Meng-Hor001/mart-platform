package kh.edu.istad.platform.application.handler;

import kh.edu.istad.platform.application.dto.CustomerResponse;
import kh.edu.istad.platform.application.dto.PageResult;
import kh.edu.istad.platform.application.exception.CustomerNotFoundException;
import kh.edu.istad.platform.application.mapper.CustomerDataMapper;
import kh.edu.istad.platform.application.port.out.CustomerRepository;
import kh.edu.istad.platform.customer.domain.valueobject.CustomerStatus;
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

    @Transactional
    public PageResult<CustomerResponse> getAllCustomers(CustomerStatus status, int page, int size) {
        int safePage = Math.max(page, 0);
        int safeSize = Math.clamp(size, 1, 100);
        return customerRepository.findAll(status, safePage,safeSize)
                .map(customerDataMapper::customerToCustomerResponse);
    }
}
