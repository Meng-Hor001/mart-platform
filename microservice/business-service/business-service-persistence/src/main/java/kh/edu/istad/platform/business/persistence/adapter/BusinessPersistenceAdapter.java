package kh.edu.istad.platform.business.persistence.adapter;

import com.mongodb.DuplicateKeyException;
import kh.edu.istad.platform.business.application.exception.DuplicateLegalNameException;
import kh.edu.istad.platform.business.application.port.out.BusinessRepository;
import kh.edu.istad.platform.business.domain.entity.Business;
import kh.edu.istad.platform.business.persistence.mapper.BusinessPersistenceMapper;
import kh.edu.istad.platform.business.persistence.repository.BusinessMongoRepository;
import kh.edu.istad.platform.domain.valueobject.BusinessId;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Mono;

@Component
@RequiredArgsConstructor
public class BusinessPersistenceAdapter implements BusinessRepository {
    private final BusinessMongoRepository businessMongoRepository;
    private final BusinessPersistenceMapper businessPersistenceMapper;

    @Override
    public Mono<Business> save(Business business) {
        return Mono.fromCallable(()-> businessPersistenceMapper.businessToBusinessDocument(business))
                .flatMap(businessMongoRepository::save)
                .map(businessPersistenceMapper::businessDocumentToBusiness)
                .onErrorMap(DuplicateKeyException.class, e ->
                        new DuplicateLegalNameException(
                                "Business " + business.getName().legalName() + " already exists"
                        ));
    }

    @Override
    public Mono<Business> findById(BusinessId businessId) {
        return businessMongoRepository.findById(businessId.id())
                .map(businessPersistenceMapper::businessDocumentToBusiness);
    }

    @Override
    public Mono<Boolean> existsByLegalName(String legalName) {
        return businessMongoRepository.existsByLegalName(legalName);
    }
}
