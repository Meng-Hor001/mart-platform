package kh.edu.istad.platform.persistence.adapter;

import kh.edu.istad.platform.application.dto.CustomerResponse;
import kh.edu.istad.platform.application.dto.PageResult;
import kh.edu.istad.platform.application.port.out.CustomerRepository;
import kh.edu.istad.platform.customer.domain.entity.Customer;
import kh.edu.istad.platform.customer.domain.valueobject.CustomerStatus;
import kh.edu.istad.platform.customer.domain.valueobject.Email;
import kh.edu.istad.platform.domain.valueobject.CustomerId;
import kh.edu.istad.platform.persistence.entity.CustomerEntity;
import kh.edu.istad.platform.persistence.mapper.CustomerPersistenceMapper;
import kh.edu.istad.platform.persistence.repository.CustomerJpaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
@RequiredArgsConstructor
public class CustomerPersistenceAdapter implements CustomerRepository {
    private final CustomerJpaRepository customerJpaRepository;
    private final CustomerPersistenceMapper customerPersistenceMapper;

    @Override
    public Customer save(Customer customer) {
        CustomerEntity entity = customerPersistenceMapper.customerToCustomerEntity(customer);
        CustomerEntity saved = customerJpaRepository.save(entity);
        return customerPersistenceMapper.customerEntityToCustomer(saved);
    }

    @Override
    public Optional<Customer> findById(CustomerId customerId) {
        return customerJpaRepository.findById(customerId.id())
                .map(customerPersistenceMapper::customerEntityToCustomer);
    }

    @Override
    public boolean existsByEmail(Email email) {
        return customerJpaRepository.existsByEmail(email.value());
    }

    @Override
    public PageResult<Customer> findAll(CustomerStatus status, int page, int size) {
        Pageable pageable = PageRequest.of(page, size, Sort.by("createdAt"). descending());

        Page<CustomerEntity> result = (status == null)
                ? customerJpaRepository.findAll(pageable)
                : customerJpaRepository.findByStatus(status.name(), pageable);
        return new PageResult<>(
                result.getContent().stream()
                        .map(customerPersistenceMapper::customerEntityToCustomer)
                        .toList(),
                result.getNumber(),
                result.getSize(),
                result.getTotalElements(),
                result.getTotalPages()
        );
    }

}
