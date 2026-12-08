package kh.edu.istad.platform.business.restapi.controller;

import jakarta.validation.Valid;
import kh.edu.istad.platform.business.application.dto.BusinessResponse;
import kh.edu.istad.platform.business.application.dto.ProductResponse;
import kh.edu.istad.platform.business.application.dto.RegisterBusinessCommand;
import kh.edu.istad.platform.business.application.usecase.CreateBusinessUseCase;
import kh.edu.istad.platform.business.application.usecase.QueryBusinessUseCase;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.net.URI;
import java.util.UUID;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/businesses")
public class BusinessController {
    private final CreateBusinessUseCase createBusinessUseCase;
    private final QueryBusinessUseCase queryBusinessUseCase;

    @PostMapping
    public Mono<ResponseEntity<BusinessResponse>> createBusiness(
            @Valid @RequestBody RegisterBusinessCommand command,
            UriComponentsBuilder uriBuilder
            ){
        return createBusinessUseCase.createBusiness(command)
                .map(response -> {
                    URI location = uriBuilder.path("/api/businesses/{id}")
                            .buildAndExpand(response.id())
                            .toUri();
                    return ResponseEntity.created(location).body(response);
                });
    }

    @GetMapping("/{id}")
    public Mono<BusinessResponse> getBusinessById(@PathVariable UUID id){
        return queryBusinessUseCase.getBusinessById(id);
    }

    @GetMapping("/{id}/products")
    public Flux<ProductResponse> getBusinessProducts(@PathVariable UUID id){
        return queryBusinessUseCase.getBusinessProducts(id);
    }
}
