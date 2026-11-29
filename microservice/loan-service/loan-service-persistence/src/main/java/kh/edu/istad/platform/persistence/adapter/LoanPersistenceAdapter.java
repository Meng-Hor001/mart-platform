package kh.edu.istad.platform.persistence.adapter;

import kh.edu.istad.platform.application.ports.out.LoanRepository;
import kh.edu.istad.platform.domain.valueobject.LoanId;
import kh.edu.istad.platform.domain.valueobject.MemberId;
import kh.edu.istad.platform.loan.domain.entity.Loan;
import kh.edu.istad.platform.loan.domain.valueobject.LoanStatus;
import kh.edu.istad.platform.persistence.entity.LoanEntity;
import kh.edu.istad.platform.persistence.mapper.LoanPersistenceMapper;
import kh.edu.istad.platform.persistence.repository.LoanJpaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
@RequiredArgsConstructor
public class LoanPersistenceAdapter implements LoanRepository {
    private final LoanJpaRepository loanJpaRepository;
    private final LoanPersistenceMapper loanPersistenceMapper;

    @Override
    public Loan save(Loan loan) {
        LoanEntity saved = loanJpaRepository.save(loanPersistenceMapper.loanToLoanEntity(loan));
        return loanPersistenceMapper.loanEntityToLoan(saved);
    }

    @Override
    public List<Loan> findAll() {
        return loanJpaRepository.findAll().stream()
                .map(loanPersistenceMapper::loanEntityToLoan)
                .toList();
    }

    @Override
    public Optional<Loan> findById(LoanId loanId) {
        return loanJpaRepository.findById(loanId.id())
                .map(loanPersistenceMapper::loanEntityToLoan);
    }

    @Override
    public List<Loan> findActiveByMemberId(MemberId memberId) {
        return loanJpaRepository.findByMemberIdAndStatusIn(
                memberId.id(),
                List.of(LoanStatus.ACTIVE, LoanStatus.EXTENDED, LoanStatus.OVERDUE))
                .stream()
                .map(loanPersistenceMapper::loanEntityToLoan)
                .toList();
    }
}
