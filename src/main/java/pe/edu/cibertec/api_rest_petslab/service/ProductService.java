package pe.edu.cibertec.api_rest_petslab.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import pe.edu.cibertec.api_rest_petslab.dto.ProductRequestDto;
import pe.edu.cibertec.api_rest_petslab.dto.ProductResponseDto;
import pe.edu.cibertec.api_rest_petslab.exception.ResourceNotFoundException;
import pe.edu.cibertec.api_rest_petslab.model.Category;
import pe.edu.cibertec.api_rest_petslab.model.Product;
import pe.edu.cibertec.api_rest_petslab.repository.CategoryRepository;
import pe.edu.cibertec.api_rest_petslab.repository.ProductRepository;
import pe.edu.cibertec.api_rest_petslab.util.ProductMapperConfig;

import java.util.List;

@RequiredArgsConstructor
@Service
public class ProductService {

    private final ProductRepository productRepository;
    private final CategoryRepository categoryRepository;

    public List<ProductResponseDto> findAll() {

        return productRepository.findAll()
                .stream()
                .map(ProductMapperConfig::convertirDto)
                .toList();

    }

    public ProductResponseDto findById(Long id) {

        Product product = productRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Producto no encontrado."));

        return ProductMapperConfig.convertirDto(product);

    }

    public ProductResponseDto save(ProductRequestDto request) {

        Category category = categoryRepository.findById(request.getCategoryid())
                .orElseThrow(() ->
                        new ResourceNotFoundException("Categoría no encontrada."));

        Product product = ProductMapperConfig.convertirEntidad(request);

        product.setCategory(category);

        product = productRepository.save(product);

        return ProductMapperConfig.convertirDto(product);

    }

    public ProductResponseDto update(Long id, ProductRequestDto request) {

        Product product = productRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Producto no encontrado."));

        Category category = categoryRepository.findById(request.getCategoryid())
                .orElseThrow(() ->
                        new ResourceNotFoundException("Categoría no encontrada."));

        product.setProductcode(request.getCodigo());
        product.setProductname(request.getNombre());
        product.setDescription(request.getDescripcion());
        product.setUnitprice(request.getPrecio());
        product.setUnitsinstock(request.getStock());
        product.setActive(request.getActive());
        product.setCategory(category);

        product = productRepository.save(product);

        return ProductMapperConfig.convertirDto(product);

    }

    public void delete(Long id) {

        Product product = productRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Producto no encontrado."));

        productRepository.delete(product);

    }

}