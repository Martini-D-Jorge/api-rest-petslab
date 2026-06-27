package pe.edu.cibertec.api_rest_petslab.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import pe.edu.cibertec.api_rest_petslab.dto.CategoryRequestDto;
import pe.edu.cibertec.api_rest_petslab.dto.CategoryResponseDto;
import pe.edu.cibertec.api_rest_petslab.exception.ResourceNotFoundException;
import pe.edu.cibertec.api_rest_petslab.model.Category;
import pe.edu.cibertec.api_rest_petslab.repository.CategoryRepository;
import pe.edu.cibertec.api_rest_petslab.util.CategoryMapperConfig;

import java.util.List;

@RequiredArgsConstructor
@Service
public class CategoryService {

    private final CategoryRepository categoryRepository;

    public List<CategoryResponseDto> findAll() {

        return categoryRepository.findAll()
                .stream()
                .map(CategoryMapperConfig::convertirDto)
                .toList();

    }

    public CategoryResponseDto findById(Long id) {

        Category category = categoryRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Categoría no encontrada."));

        return CategoryMapperConfig.convertirDto(category);

    }

    public CategoryResponseDto save(CategoryRequestDto request) {

        Category category = CategoryMapperConfig.convertirEntidad(request);

        category = categoryRepository.save(category);

        return CategoryMapperConfig.convertirDto(category);

    }

    public CategoryResponseDto update(Long id,
                                      CategoryRequestDto request) {

        Category currentCategory = categoryRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Categoría no encontrada."));

        currentCategory.setCategoryname(request.getNombre());
        currentCategory.setDescription(request.getDescripcion());
        currentCategory.setActive(request.getActive());

        currentCategory = categoryRepository.save(currentCategory);

        return CategoryMapperConfig.convertirDto(currentCategory);

    }

    public void delete(Long id) {

        Category category = categoryRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Categoría no encontrada."));

        categoryRepository.delete(category);

    }

}