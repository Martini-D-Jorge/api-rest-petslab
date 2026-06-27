package pe.edu.cibertec.api_rest_petslab.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pe.edu.cibertec.api_rest_petslab.model.Category;

import java.util.List;

public interface CategoryRepository extends JpaRepository<Category, Long> {

    List<Category> findByActive(Boolean active);

}
