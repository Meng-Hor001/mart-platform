package kh.edu.istad.platform.restapi.controller;

import jakarta.validation.Valid;
import kh.edu.istad.platform.application.dto.CustomerResponse;
import kh.edu.istad.platform.application.dto.PageResult;
import kh.edu.istad.platform.application.dto.RegisterCustomerCommand;
import kh.edu.istad.platform.application.port.in.CustomerApplicationService;
import kh.edu.istad.platform.customer.domain.valueobject.CustomerStatus;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.UUID;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/customers")
public class CustomerController {
    private final CustomerApplicationService customerApplicationService;

    @GetMapping("/{id}")
    public CustomerResponse getCustomerById(@PathVariable UUID id){
        return customerApplicationService.getCustomerById(id);
    }

    @GetMapping
    public PageResult<CustomerResponse> getAllCustomers(
            @RequestParam(required = false)CustomerStatus status,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size
            ){
        return customerApplicationService.getAllCustomers(status, page, size);
    }
    @PostMapping
    public ResponseEntity<CustomerResponse> registerCustomer(
            @Valid @RequestBody RegisterCustomerCommand command
            ){
        CustomerResponse response = customerApplicationService.registerCustomer(command);
        URI location = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(response.id())
                .toUri();

        return ResponseEntity.created(location).body(response);
    }
}
