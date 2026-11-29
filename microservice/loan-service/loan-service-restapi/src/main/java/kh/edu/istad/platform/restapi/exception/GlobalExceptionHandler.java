package kh.edu.istad.platform.restapi.exception;

import jakarta.validation.ConstraintViolationException;
import kh.edu.istad.platform.application.exception.BookNotFoundException;
import kh.edu.istad.platform.application.exception.MemberNotFoundException;
import kh.edu.istad.platform.application.exception.RemoteServiceUnavailableException;
import kh.edu.istad.platform.application.exception.RemoteValidationException;
import kh.edu.istad.platform.domain.exception.DomainException;
import kh.edu.istad.platform.loan.domain.exception.CopyNotAvailableException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

@RestControllerAdvice
public class GlobalExceptionHandler extends ResponseEntityExceptionHandler {
    @ExceptionHandler({MemberNotFoundException.class, BookNotFoundException.class})
    public ProblemDetail handleNotFound(RuntimeException e) {
        return problem(HttpStatus.NOT_FOUND, "Resource not found", e);
    }

    @ExceptionHandler(CopyNotAvailableException.class)
    public ProblemDetail handleCopyNotAvailable(CopyNotAvailableException e) {
        return problem(HttpStatus.CONFLICT, "Copy not available", e);
    }

    @ExceptionHandler(DomainException.class)
    public ProblemDetail handleDomain(DomainException e) {
        return problem(HttpStatus.UNPROCESSABLE_CONTENT, "Business rule violated", e);
    }

    @ExceptionHandler(RemoteValidationException.class)
    public ProblemDetail handleRemoteValidation(RemoteValidationException e) {
        return problem(HttpStatus.UNPROCESSABLE_CONTENT, "Invalid response from upstream service", e);
    }

    @ExceptionHandler(RemoteServiceUnavailableException.class)
    public ProblemDetail handleRemoteUnavailable(RemoteServiceUnavailableException e) {
        return problem(HttpStatus.SERVICE_UNAVAILABLE, "Upstream service unavailable", e);
    }

    @ExceptionHandler(ConstraintViolationException.class)
    public ProblemDetail handleConstraintViolation(ConstraintViolationException e) {
        return problem(HttpStatus.BAD_REQUEST, "Validation failed", e);
    }

    private ProblemDetail problem(HttpStatus status, String title, Exception e) {
        ProblemDetail problemDetail = ProblemDetail.forStatusAndDetail(status, e.getMessage());
        problemDetail.setTitle(title);
        return problemDetail;
    }
}
