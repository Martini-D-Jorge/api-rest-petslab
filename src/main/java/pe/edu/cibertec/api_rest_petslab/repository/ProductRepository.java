package pe.edu.cibertec.api_rest_petslab.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pe.edu.cibertec.api_rest_petslab.model.Product;

import java.util.List;

public interface ProductRepository extends JpaRepository<Product, Long> {

    List<Product> findByActive(Boolean active);

}

