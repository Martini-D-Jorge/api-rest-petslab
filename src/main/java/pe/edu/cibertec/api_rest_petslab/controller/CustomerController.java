package pe.edu.cibertec.api_rest_petslab.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import pe.edu.cibertec.api_rest_petslab.dto.CustomerRequestDto;
import pe.edu.cibertec.api_rest_petslab.dto.CustomerResponseDto;
import pe.edu.cibertec.api_rest_petslab.dto.GenericResponseDto;
import pe.edu.cibertec.api_rest_petslab.service.CustomerService;

import java.util.List;

@RequiredArgsConstructor
@RestController
@RequestMapping("/api/v1/customers")
public class CustomerController {

    private final CustomerService customerService;

    @GetMapping
    public ResponseEntity<GenericResponseDto<List<CustomerResponseDto>>> findAll() {

        List<CustomerResponseDto> customers = customerService.findAll();

        if (customers.isEmpty()) {
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        }

        GenericResponseDto<List<CustomerResponseDto>> response =
                GenericResponseDto.<List<CustomerResponseDto>>builder()
                        .response(customers)
                        .build();

        return new ResponseEntity<>(response, HttpStatus.OK);

    }

    @GetMapping("/{id}")
    public ResponseEntity<GenericResponseDto<CustomerResponseDto>> findById(
            @PathVariable Long id) {

        CustomerResponseDto customer = customerService.findById(id);

        GenericResponseDto<CustomerResponseDto> response =
                GenericResponseDto.<CustomerResponseDto>builder()
                        .response(customer)
                        .build();

        return new ResponseEntity<>(response, HttpStatus.OK);

    }

    @PostMapping
    public ResponseEntity<GenericResponseDto<CustomerResponseDto>> save(
            @RequestBody CustomerRequestDto request) {

        CustomerResponseDto customer = customerService.save(request);

        GenericResponseDto<CustomerResponseDto> response =
                GenericResponseDto.<CustomerResponseDto>builder()
                        .response(customer)
                        .build();

        return new ResponseEntity<>(response, HttpStatus.CREATED);

    }

    @PutMapping("/{id}")
    public ResponseEntity<GenericResponseDto<CustomerResponseDto>> update(
            @PathVariable Long id,
            @RequestBody CustomerRequestDto request) {

        CustomerResponseDto customer = customerService.update(id, request);

        GenericResponseDto<CustomerResponseDto> response =
                GenericResponseDto.<CustomerResponseDto>builder()
                        .response(customer)
                        .build();

        return new ResponseEntity<>(response, HttpStatus.OK);

    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(
            @PathVariable Long id) {

        customerService.delete(id);

        return new ResponseEntity<>(HttpStatus.NO_CONTENT);

    }

}