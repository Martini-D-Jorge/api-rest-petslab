package pe.edu.cibertec.api_rest_petslab.util;

import lombok.NoArgsConstructor;
import pe.edu.cibertec.api_rest_petslab.dto.ProductRequestDto;
import pe.edu.cibertec.api_rest_petslab.dto.ProductResponseDto;
import pe.edu.cibertec.api_rest_petslab.model.Product;

@NoArgsConstructor
public final class ProductMapperConfig {

    public static ProductResponseDto convertirDto(Product product) {

        ProductResponseDto dto = new ProductResponseDto();

        dto.setId(product.getProductid());
        dto.setCodigo(product.getProductcode());
        dto.setNombre(product.getProductname());
        dto.setDescripcion(product.getDescription());
        dto.setPrecio(product.getUnitprice());
        dto.setStock(product.getUnitsinstock());
        dto.setActive(product.getActive());

        if (product.getCategory() != null) {
            dto.setCategoria(product.getCategory().getCategoryname());
        }

        return dto;

    }

    public static Product convertirEntidad(ProductRequestDto request) {

        Product product = new Product();

        product.setProductcode(request.getCodigo());
        product.setProductname(request.getNombre());
        product.setDescription(request.getDescripcion());
        product.setUnitprice(request.getPrecio());
        product.setUnitsinstock(request.getStock());
        product.setActive(request.getActive());

        // La categoría se asigna en ProductService

        return product;

    }

}