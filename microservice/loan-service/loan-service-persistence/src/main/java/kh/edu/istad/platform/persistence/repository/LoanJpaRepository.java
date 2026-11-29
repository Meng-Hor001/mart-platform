package kh.edu.istad.platform.persistence.repository;

import kh.edu.istad.platform.loan.domain.valueobject.LoanStatus;
import kh.edu.istad.platform.persistence.entity.LoanEntity;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Collection;
import java.util.List;
import java.util.UUID;

public interface LoanJpaRepository extends JpaRepository<LoanEntity, UUID> {
    List<LoanEntity> findByMemberIdAndStatusIn(UUID memberId, Collection<LoanStatus> statuses);

    @Override
    @EntityGraph(attributePaths = "items")
    List<LoanEntity> findAll();

}
