package kh.edu.istad.platform.restclient.dto;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

public record BookResponse(
        UUID bookId,
        String title,
        List<UUID> availableCopies,
        BigDecimal replacementCost
) {
}
