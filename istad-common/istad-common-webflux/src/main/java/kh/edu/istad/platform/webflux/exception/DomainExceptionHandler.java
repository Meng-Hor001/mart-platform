package kh.edu.istad.platform.webflux.exception;

import jakarta.validation.ConstraintViolationException;
import kh.edu.istad.platform.domain.exception.ConflictException;
import kh.edu.istad.platform.domain.exception.DomainException;
import kh.edu.istad.platform.domain.exception.NotFoundException;
import kh.edu.istad.platform.webflux.dto.ErrorApiResponse;
import org.springframework.core.Ordered;
import org.springframework.core.annotation.Order;
import org.springframework.http.*;
import org.springframework.validation.ObjectError;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.bind.support.WebExchangeBindException;
import org.springframework.web.reactive.result.method.annotation.ResponseEntityExceptionHandler;
import org.springframework.web.server.ServerWebExchange;
import org.springframework.web.server.ServerWebInputException;
import reactor.core.publisher.Mono;

import java.util.LinkedHashMap;
import java.util.Map;

@RestControllerAdvice
@Order(Ordered.LOWEST_PRECEDENCE)
public class DomainExceptionHandler extends ResponseEntityExceptionHandler {
    @ExceptionHandler(NotFoundException.class)
    public ResponseEntity<ErrorApiResponse> handleNotFound(NotFoundException e, ServerWebExchange exchange) {
        return build(HttpStatus.NOT_FOUND, "Resource not found", e.getMessage(), exchange);
    }

    @ExceptionHandler(ConflictException.class)
    public ResponseEntity<ErrorApiResponse> handleConflict(ConflictException e, ServerWebExchange exchange) {
        return build(HttpStatus.CONFLICT, "Conflict", e.getMessage(), exchange);
    }

    @ExceptionHandler(DomainException.class)
    public ResponseEntity<ErrorApiResponse> handleDomain(DomainException e, ServerWebExchange exchange) {
        return build(HttpStatus.UNPROCESSABLE_CONTENT, "Business rule violated", e.getMessage(), exchange);
    }

    @ExceptionHandler(WebExchangeBindException.class)
    public ResponseEntity<ErrorApiResponse> handleBind(WebExchangeBindException e, ServerWebExchange exchange) {
        Map<Object, String> errors = new LinkedHashMap<>();
        e.getFieldErrors().forEach(err -> errors.putIfAbsent(err.getField(), err.getDefaultMessage()));
        e.getGlobalErrors().forEach(err -> errors.putIfAbsent(err.getObjectName(), err.getDefaultMessage()));
        return ResponseEntity.badRequest()
                .body(ErrorApiResponse.validation(path(exchange), errors));
    }

    @ExceptionHandler(ConstraintViolationException.class)
    public ResponseEntity<ErrorApiResponse> handleConstraintViolation(ConstraintViolationException e, ServerWebExchange exchange) {
        return build(HttpStatus.BAD_REQUEST, "Validation failed", e.getMessage(), exchange);
    }

    @ExceptionHandler(ServerWebInputException.class)
    public ResponseEntity<ErrorApiResponse> handleBadInput(ServerWebInputException e, ServerWebExchange exchange) {
        return build(HttpStatus.BAD_REQUEST, "Bad request", e.getReason(), exchange);
    }

    private ResponseEntity<ErrorApiResponse> build(HttpStatus status, String error, String message, ServerWebExchange exchange) {
        return ResponseEntity.status(status)
                .body(ErrorApiResponse.of(status.value(), error, message, path(exchange)));
    }

    private String path(ServerWebExchange exchange) {
        return exchange.getRequest().getPath().value();
    }
}
