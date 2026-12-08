package kh.edu.istad.platform.business.application.port.out;

import kh.edu.istad.platform.business.domain.entity.Business;
import kh.edu.istad.platform.domain.valueobject.BusinessId;
import reactor.core.publisher.Mono;

public interface BusinessRepository  {
    Mono<Business> save(Business business);

    Mono<Business> findById(BusinessId businessId);

    Mono<Boolean> existsByLegalName(String legalName);
}
