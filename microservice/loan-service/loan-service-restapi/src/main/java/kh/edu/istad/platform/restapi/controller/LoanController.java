package kh.edu.istad.platform.restapi.controller;

import jakarta.validation.Valid;
import kh.edu.istad.platform.application.dto.CreateLoanCommand;
import kh.edu.istad.platform.application.dto.CreateLoanResponse;
import kh.edu.istad.platform.application.ports.in.LoanApplicationService;
import kh.edu.istad.platform.loan.domain.valueobject.LoanStatus;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import kh.edu.istad.platform.application.dto.LoanResponse;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("api/loans")
public class LoanController {
    private final LoanApplicationService loanApplicationService;

    @GetMapping
    public List<LoanResponse> getAllLoans(){
        return loanApplicationService.getAllLoans();
    }

    @PostMapping
    public ResponseEntity<CreateLoanResponse> createLoan(@Valid @RequestBody CreateLoanCommand command) {
        CreateLoanResponse response = loanApplicationService.createLoan(command);

        HttpStatus status = response.loanStatus() == LoanStatus.CANCELLED
                ? HttpStatus.CONFLICT
                : HttpStatus.CREATED;
        return ResponseEntity.status(status).body(response);
    }
}
