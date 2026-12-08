package kh.edu.istad.platform.business.application.dto;

import java.util.List;
import java.util.UUID;

public record BusinessResponse (
        UUID id,
        String legalName,
        String displayName,
        String email,
        String phoneNumber,
        boolean active,
        List<ProductResponse> products
){
}
