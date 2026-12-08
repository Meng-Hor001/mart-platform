package kh.edu.istad.platform.business.application.dto;

import java.math.BigDecimal;
import java.util.UUID;

public record ProductResponse(
        UUID id,
        String name,
        BigDecimal price,
        int quantity,
        boolean available
) {
}
