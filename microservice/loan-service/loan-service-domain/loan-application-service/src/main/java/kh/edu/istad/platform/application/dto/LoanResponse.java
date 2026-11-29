package kh.edu.istad.platform.application.dto;

import kh.edu.istad.platform.loan.domain.valueobject.LoanStatus;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

public record LoanResponse(
        UUID loanId,
        UUID memberId,
        LoanStatus status,
        LocalDate borrowedOn,
        LocalDate dueOn,
        BigDecimal fine,
        int extensionCount,
        List<LoanItemResponse> items,
        List<String> failureMessages
) {
}
