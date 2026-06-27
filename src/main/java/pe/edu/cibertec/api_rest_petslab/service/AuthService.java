package pe.edu.cibertec.api_rest_petslab.service;

import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import pe.edu.cibertec.api_rest_petslab.dto.LoginRequestDto;
import pe.edu.cibertec.api_rest_petslab.dto.LoginResponseDto;
import pe.edu.cibertec.api_rest_petslab.exception.ResourceNotFoundException;
import pe.edu.cibertec.api_rest_petslab.model.User;
import pe.edu.cibertec.api_rest_petslab.repository.UserRepository;

@RequiredArgsConstructor
@Service
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public LoginResponseDto login(LoginRequestDto request) {

        User user = userRepository.findByUsername(request.getUsername())
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Usuario no encontrado."));

        if (!passwordEncoder.matches(
                request.getPassword(),
                user.getPassword())) {

            throw new ResourceNotFoundException(
                    "Usuario o contraseña incorrectos.");

        }

        LoginResponseDto response = new LoginResponseDto();

        response.setUsername(user.getUsername());
        response.setRole(user.getRole().name());
        response.setMessage("Inicio de sesión exitoso.");

        return response;

    }

}