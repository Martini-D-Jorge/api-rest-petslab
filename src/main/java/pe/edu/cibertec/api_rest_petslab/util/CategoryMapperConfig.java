package pe.edu.cibertec.api_rest_petslab.util;

import lombok.NoArgsConstructor;
import pe.edu.cibertec.api_rest_petslab.dto.CategoryRequestDto;
import pe.edu.cibertec.api_rest_petslab.dto.CategoryResponseDto;
import pe.edu.cibertec.api_rest_petslab.model.Category;

@NoArgsConstructor
public final class CategoryMapperConfig {

    public static CategoryResponseDto convertirDto(Category category) {

        CategoryResponseDto dto = new CategoryResponseDto();

        dto.setId(category.getCategoryid());
        dto.setNombre(category.getCategoryname());
        dto.setDescripcion(category.getDescription());
        dto.setActive(category.getActive());

        return dto;

    }

    public static Category convertirEntidad(CategoryRequestDto request) {

        Category category = new Category();

        category.setCategoryname(request.getNombre());
        category.setDescription(request.getDescripcion());
        category.setActive(request.getActive());

        return category;

    }

}