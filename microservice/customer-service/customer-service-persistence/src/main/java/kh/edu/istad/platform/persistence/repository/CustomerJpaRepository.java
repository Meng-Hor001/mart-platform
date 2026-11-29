package kh.edu.istad.platform.persistence.repository;

import kh.edu.istad.platform.persistence.entity.CustomerEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface CustomerJpaRepository extends JpaRepository<CustomerEntity, UUID> {

    boolean existsByEmail(String email);

    Page<CustomerEntity> findByStatus(String status, Pageable pageable);
}
