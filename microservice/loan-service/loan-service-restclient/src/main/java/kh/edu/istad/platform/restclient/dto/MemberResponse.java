package kh.edu.istad.platform.restclient.dto;

import java.math.BigDecimal;
import java.util.UUID;

public record MemberResponse(
        UUID memberId,
        Boolean active,
        Integer borrowLimit,
        BigDecimal unpaidFines
) {
}
