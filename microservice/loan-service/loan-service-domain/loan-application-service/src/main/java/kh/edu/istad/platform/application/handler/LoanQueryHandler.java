package kh.edu.istad.platform.application.handler;

import kh.edu.istad.platform.application.dto.LoanResponse;
import kh.edu.istad.platform.application.mapper.LoanDataMapper;
import kh.edu.istad.platform.application.ports.out.LoanRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Component
@RequiredArgsConstructor
public class LoanQueryHandler {

    private final LoanRepository loanRepository;
    private final LoanDataMapper loanDataMapper;

    @Transactional(readOnly = true)
    public List<LoanResponse> getAllLoans() {
        return loanDataMapper.loansToLoanResponses(loanRepository.findAll());
    }
}
