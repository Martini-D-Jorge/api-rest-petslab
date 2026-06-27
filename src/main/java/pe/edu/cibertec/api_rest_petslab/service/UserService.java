package pe.edu.cibertec.api_rest_petslab.service;

import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import pe.edu.cibertec.api_rest_petslab.dto.UserRequestDto;
import pe.edu.cibertec.api_rest_petslab.dto.UserResponseDto;
import pe.edu.cibertec.api_rest_petslab.exception.ResourceNotFoundException;
import pe.edu.cibertec.api_rest_petslab.model.User;
import pe.edu.cibertec.api_rest_petslab.repository.UserRepository;
import pe.edu.cibertec.api_rest_petslab.util.UserMapperConfig;

import java.util.List;

@RequiredArgsConstructor
@Service
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public List<UserResponseDto> findAll() {

        return userRepository.findAll()
                .stream()
                .map(UserMapperConfig::convertirDto)
                .toList();

    }

    public UserResponseDto findById(Long id) {

        User user = userRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Usuario no encontrado."));

        return UserMapperConfig.convertirDto(user);

    }

    public UserResponseDto save(UserRequestDto request) {

        User user = UserMapperConfig.convertirEntidad(request);

        user.setPassword(
                passwordEncoder.encode(request.getPassword()));

        user = userRepository.save(user);

        return UserMapperConfig.convertirDto(user);

    }

    public UserResponseDto update(Long id,
                                  UserRequestDto request) {

        User currentUser = userRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Usuario no encontrado."));

        currentUser.setUsername(request.getUsername());

        if (request.getPassword() != null &&
                !request.getPassword().isBlank()) {

            currentUser.setPassword(
                    passwordEncoder.encode(request.getPassword()));

        }

        currentUser.setRole(request.getRole());

        currentUser.setActive(request.getActive());

        currentUser = userRepository.save(currentUser);

        return UserMapperConfig.convertirDto(currentUser);

    }

    public void delete(Long id) {

        User user = userRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Usuario no encontrado."));

        userRepository.delete(user);

    }

}