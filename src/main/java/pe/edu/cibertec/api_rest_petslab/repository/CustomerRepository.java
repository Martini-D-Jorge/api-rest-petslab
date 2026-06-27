package pe.edu.cibertec.api_rest_petslab.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pe.edu.cibertec.api_rest_petslab.model.Customer;

import java.util.List;

public interface CustomerRepository extends JpaRepository<Customer, Long> {

    List<Customer> findByActive(Boolean active);

}

