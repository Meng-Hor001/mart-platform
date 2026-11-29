package kh.edu.istad.platform.application.port.out;

import kh.edu.istad.platform.application.dto.CustomerResponse;
import kh.edu.istad.platform.application.dto.PageResult;
import kh.edu.istad.platform.customer.domain.entity.Customer;
import kh.edu.istad.platform.customer.domain.valueobject.CustomerStatus;
import kh.edu.istad.platform.customer.domain.valueobject.Email;
import kh.edu.istad.platform.domain.valueobject.CustomerId;

import java.util.Optional;

public interface CustomerRepository {
    Customer save(Customer customer);

    Optional<Customer> findById(CustomerId customerId);

    boolean existsByEmail(Email email);

    PageResult<Customer> findAll(CustomerStatus status, int page, int size);
}
