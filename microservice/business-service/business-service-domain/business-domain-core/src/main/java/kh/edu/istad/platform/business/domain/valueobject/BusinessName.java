package kh.edu.istad.platform.business.domain.valueobject;

import static kh.edu.istad.platform.business.domain.validation.DomainGuard.requireText;

public record BusinessName(
        String legalName,
        String displayName
) {
    public BusinessName {
        legalName   = requireText(legalName, "legalName", 100);
        displayName = requireText(displayName, "displayName", 100);
    }
}
