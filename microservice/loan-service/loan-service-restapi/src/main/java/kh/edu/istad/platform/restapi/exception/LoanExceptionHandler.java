package kh.edu.istad.platform.restapi.exception;

import jakarta.servlet.http.HttpServletRequest;
import kh.edu.istad.platform.application.exception.RemoteServiceUnavailableException;
import kh.edu.istad.platform.application.exception.RemoteValidationException;
import kh.edu.istad.platform.loan.domain.exception.CopyNotAvailableException;
import kh.edu.istad.platform.main.dto.ErrorApiResponse;
import org.springframework.core.Ordered;
import org.springframework.core.annotation.Order;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
@Order(Ordered.HIGHEST_PRECEDENCE)
public class LoanExceptionHandler {
    @ExceptionHandler(RemoteServiceUnavailableException.class)
    public ResponseEntity<ErrorApiResponse> handleRemoteUnavailable(RemoteServiceUnavailableException e, HttpServletRequest request) {
        return ResponseEntity.status(HttpStatus.SERVICE_UNAVAILABLE)
                .body(ErrorApiResponse.of(503, "Upstream service unavailable", e.getMessage(), request.getRequestURI()));
    }

    @ExceptionHandler(RemoteValidationException.class)
    public ResponseEntity<ErrorApiResponse> handleRemoteValidation(RemoteValidationException e, HttpServletRequest request) {
        return ResponseEntity.status(HttpStatus.UNPROCESSABLE_CONTENT)
                .body(ErrorApiResponse.of(422, "Invalid response from upstream service", e.getMessage(), request.getRequestURI()));
    }

    @ExceptionHandler(CopyNotAvailableException.class)
    public ResponseEntity<ErrorApiResponse> handleCopyNotAvailable(CopyNotAvailableException e, HttpServletRequest request) {
        return ResponseEntity.status(HttpStatus.CONFLICT)
                .body(ErrorApiResponse.of(409, "Copy not available", e.getMessage(), request.getRequestURI()));
    }
}
