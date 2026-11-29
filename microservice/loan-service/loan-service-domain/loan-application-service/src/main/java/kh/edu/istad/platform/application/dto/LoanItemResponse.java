package kh.edu.istad.platform.application.dto;

import kh.edu.istad.platform.loan.domain.valueobject.BookCondition;

import java.util.UUID;

public record LoanItemResponse(
        Long itemId,
        UUID bookId,
        UUID copyId,
        String title,
        BookCondition condition,
        String damagePhotoUrl
) {
}
