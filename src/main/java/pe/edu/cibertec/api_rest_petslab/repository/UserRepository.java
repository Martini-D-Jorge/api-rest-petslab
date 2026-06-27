package pe.edu.cibertec.api_rest_petslab.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pe.edu.cibertec.api_rest_petslab.model.User;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {

    Optional<User> findByUsername(String username);

}

