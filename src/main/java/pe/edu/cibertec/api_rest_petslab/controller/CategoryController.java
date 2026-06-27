package pe.edu.cibertec.api_rest_petslab.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import pe.edu.cibertec.api_rest_petslab.dto.CategoryRequestDto;
import pe.edu.cibertec.api_rest_petslab.dto.CategoryResponseDto;
import pe.edu.cibertec.api_rest_petslab.dto.GenericResponseDto;
import pe.edu.cibertec.api_rest_petslab.service.CategoryService;

import java.util.List;

@RequiredArgsConstructor
@RestController
@RequestMapping("/api/v1/categories")
public class CategoryController {

    private final CategoryService categoryService;

    @GetMapping
    public ResponseEntity<GenericResponseDto<List<CategoryResponseDto>>> findAll() {

        List<CategoryResponseDto> categories = categoryService.findAll();

        if (categories.isEmpty()) {
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        }

        GenericResponseDto<List<CategoryResponseDto>> response =
                GenericResponseDto.<List<CategoryResponseDto>>builder()
                        .response(categories)
                        .build();

        return new ResponseEntity<>(response, HttpStatus.OK);

    }

    @GetMapping("/{id}")
    public ResponseEntity<GenericResponseDto<CategoryResponseDto>> findById(
            @PathVariable Long id) {

        CategoryResponseDto category = categoryService.findById(id);

        GenericResponseDto<CategoryResponseDto> response =
                GenericResponseDto.<CategoryResponseDto>builder()
                        .response(category)
                        .build();

        return new ResponseEntity<>(response, HttpStatus.OK);

    }

    @PostMapping
    public ResponseEntity<GenericResponseDto<CategoryResponseDto>> save(
            @RequestBody CategoryRequestDto request) {

        CategoryResponseDto category = categoryService.save(request);

        GenericResponseDto<CategoryResponseDto> response =
                GenericResponseDto.<CategoryResponseDto>builder()
                        .response(category)
                        .build();

        return new ResponseEntity<>(response, HttpStatus.CREATED);

    }

    @PutMapping("/{id}")
    public ResponseEntity<GenericResponseDto<CategoryResponseDto>> update(
            @PathVariable Long id,
            @RequestBody CategoryRequestDto request) {

        CategoryResponseDto category = categoryService.update(id, request);

        GenericResponseDto<CategoryResponseDto> response =
                GenericResponseDto.<CategoryResponseDto>builder()
                        .response(category)
                        .build();

        return new ResponseEntity<>(response, HttpStatus.OK);

    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(
            @PathVariable Long id) {

        categoryService.delete(id);

        return new ResponseEntity<>(HttpStatus.NO_CONTENT);

    }

}