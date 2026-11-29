package kh.edu.istad.platform.webflux.dto;

import java.time.Instant;
import java.util.Map;

public record ErrorApiResponse(
        int status,
        String error,
        String message,
        String path,
        Instant timestamp,
        Map<Object, String> errors
) {
    public static ErrorApiResponse of(int status, String error, String message, String path) {
        return new ErrorApiResponse(status, error, message, path, Instant.now(), null);
    }

    public static ErrorApiResponse validation(String path, Map<Object, String> errors) {
        return new ErrorApiResponse(400, "Validation failed", "Request has invalid fields", path, Instant.now(), errors);
    }
}
