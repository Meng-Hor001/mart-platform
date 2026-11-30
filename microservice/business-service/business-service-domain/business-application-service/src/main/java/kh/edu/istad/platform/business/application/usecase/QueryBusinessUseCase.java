package kh.edu.istad.platform.business.application.usecase;

import kh.edu.istad.platform.business.application.dto.BusinessResponse;
import kh.edu.istad.platform.business.application.dto.ProductResponse;
import kh.edu.istad.platform.business.application.exception.BusinessNotFoundException;
import kh.edu.istad.platform.business.application.mapper.BusinessDataMapper;
import kh.edu.istad.platform.business.application.port.out.BusinessRepository;
import kh.edu.istad.platform.business.domain.entity.Business;
import kh.edu.istad.platform.domain.valueobject.BusinessId;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.UUID;

@Component
@RequiredArgsConstructor
public class BusinessQueryHandler {
    private final BusinessRepository businessRepository;
    private final BusinessDataMapper businessDataMapper;

    public Mono<BusinessResponse> getBusinessById(UUID businessId) {
        return findBusiness(businessId)
                .map(businessDataMapper::businessToBusinessResponse);
    }

    public Flux<ProductResponse> getBusinessProducts(UUID businessId){
        return findBusiness(businessId)
                .flatMapIterable(Business::getProducts)
                .map(businessDataMapper::productToProductResponse);
    }
    public Mono<Business> findBusiness(UUID businessId){
        return businessRepository.findById(BusinessId.of(businessId))
                .switchIfEmpty(Mono.error(()->
                        new BusinessNotFoundException("Business" + businessId + "not found")));
    }
}
