package kh.edu.istad.platform.business.application.usecase;

import jakarta.validation.Valid;
import kh.edu.istad.platform.business.application.dto.BusinessResponse;
import kh.edu.istad.platform.business.application.dto.RegisterBusinessCommand;
import kh.edu.istad.platform.business.application.exception.DuplicateLegalNameException;
import kh.edu.istad.platform.business.application.mapper.BusinessDataMapper;
import kh.edu.istad.platform.business.application.port.out.BusinessRepository;
import kh.edu.istad.platform.business.domain.entity.Business;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;
import reactor.core.publisher.Mono;

@Validated
@Service
@RequiredArgsConstructor
public class BusinessRegisterCommandHandler {
    private final InitiateBusinessUseCase initiateBusinessUseCase;
    private final BusinessRepository businessRepository;
    private final BusinessDataMapper businessDataMapper;


    public Mono<BusinessResponse> createBusiness(@Valid RegisterBusinessCommand command) {
        return Mono.fromCallable(() -> initiateBusinessUseCase.initiateBusiness(command))
                .flatMap(this::checkLegalNameUnique)
                .flatMap(businessRepository::save)
                .map(businessDataMapper::businessToBusinessResponse);
    }

    private Mono<Business> checkLegalNameUnique(Business business) {
        String legalName = business.getName().legalName();
        return businessRepository.existsByLegalName(legalName)
                .flatMap(exists -> exists
                        ? Mono.<Business>error(new DuplicateLegalNameException(
                        "Business " + legalName + " already exists"))
                        : Mono.just(business));
    }
}
