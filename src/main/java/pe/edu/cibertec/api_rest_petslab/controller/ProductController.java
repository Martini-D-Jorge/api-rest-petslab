package pe.edu.cibertec.api_rest_petslab.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import pe.edu.cibertec.api_rest_petslab.dto.GenericResponseDto;
import pe.edu.cibertec.api_rest_petslab.dto.ProductRequestDto;
import pe.edu.cibertec.api_rest_petslab.dto.ProductResponseDto;
import pe.edu.cibertec.api_rest_petslab.service.ProductService;

import java.util.List;

@RequiredArgsConstructor
@RestController
@RequestMapping("/api/v1/products")
public class ProductController {

    private final ProductService productService;

    @GetMapping
    public ResponseEntity<GenericResponseDto<List<ProductResponseDto>>> findAll() {

        List<ProductResponseDto> products = productService.findAll();

        if (products.isEmpty()) {
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        }

        GenericResponseDto<List<ProductResponseDto>> response =
                GenericResponseDto.<List<ProductResponseDto>>builder()
                        .response(products)
                        .build();

        return new ResponseEntity<>(response, HttpStatus.OK);

    }

    @GetMapping("/{id}")
    public ResponseEntity<GenericResponseDto<ProductResponseDto>> findById(
            @PathVariable Long id) {

        ProductResponseDto product = productService.findById(id);

        GenericResponseDto<ProductResponseDto> response =
                GenericResponseDto.<ProductResponseDto>builder()
                        .response(product)
                        .build();

        return new ResponseEntity<>(response, HttpStatus.OK);

    }

    @PostMapping
    public ResponseEntity<GenericResponseDto<ProductResponseDto>> save(
            @RequestBody ProductRequestDto request) {

        ProductResponseDto product = productService.save(request);

        GenericResponseDto<ProductResponseDto> response =
                GenericResponseDto.<ProductResponseDto>builder()
                        .response(product)
                        .build();

        return new ResponseEntity<>(response, HttpStatus.CREATED);

    }

    @PutMapping("/{id}")
    public ResponseEntity<GenericResponseDto<ProductResponseDto>> update(
            @PathVariable Long id,
            @RequestBody ProductRequestDto request) {

        ProductResponseDto product = productService.update(id, request);

        GenericResponseDto<ProductResponseDto> response =
                GenericResponseDto.<ProductResponseDto>builder()
                        .response(product)
                        .build();

        return new ResponseEntity<>(response, HttpStatus.OK);

    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(
            @PathVariable Long id) {

        productService.delete(id);

        return new ResponseEntity<>(HttpStatus.NO_CONTENT);

    }

}