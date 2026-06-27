package pe.edu.cibertec.api_rest_petslab.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import pe.edu.cibertec.api_rest_petslab.dto.GenericResponseDto;
import pe.edu.cibertec.api_rest_petslab.dto.SaleRequestDto;
import pe.edu.cibertec.api_rest_petslab.dto.SaleResponseDto;
import pe.edu.cibertec.api_rest_petslab.service.SaleService;

import java.util.List;

@RequiredArgsConstructor
@RestController
@RequestMapping("/api/v1/sales")
public class SaleController {

    private final SaleService saleService;

    @GetMapping
    public ResponseEntity<GenericResponseDto<List<SaleResponseDto>>> findAll() {

        List<SaleResponseDto> sales = saleService.findAll();

        if (sales.isEmpty()) {
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        }

        GenericResponseDto<List<SaleResponseDto>> response =
                GenericResponseDto.<List<SaleResponseDto>>builder()
                        .response(sales)
                        .build();

        return new ResponseEntity<>(response, HttpStatus.OK);

    }

    @GetMapping("/{id}")
    public ResponseEntity<GenericResponseDto<SaleResponseDto>> findById(
            @PathVariable Long id) {

        SaleResponseDto sale = saleService.findById(id);

        GenericResponseDto<SaleResponseDto> response =
                GenericResponseDto.<SaleResponseDto>builder()
                        .response(sale)
                        .build();

        return new ResponseEntity<>(response, HttpStatus.OK);

    }

    @PostMapping
    public ResponseEntity<GenericResponseDto<SaleResponseDto>> save(
            @RequestBody SaleRequestDto request) {

        SaleResponseDto sale = saleService.save(request);

        GenericResponseDto<SaleResponseDto> response =
                GenericResponseDto.<SaleResponseDto>builder()
                        .response(sale)
                        .build();

        return new ResponseEntity<>(response, HttpStatus.CREATED);

    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(
            @PathVariable Long id) {

        saleService.delete(id);

        return new ResponseEntity<>(HttpStatus.NO_CONTENT);

    }

}