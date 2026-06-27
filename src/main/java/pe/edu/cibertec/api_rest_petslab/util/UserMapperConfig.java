package pe.edu.cibertec.api_rest_petslab.util;

import lombok.NoArgsConstructor;
import pe.edu.cibertec.api_rest_petslab.dto.UserRequestDto;
import pe.edu.cibertec.api_rest_petslab.dto.UserResponseDto;
import pe.edu.cibertec.api_rest_petslab.model.User;

@NoArgsConstructor
public final class UserMapperConfig {

    public static UserResponseDto convertirDto(User user) {

        UserResponseDto dto = new UserResponseDto();

        dto.setId(user.getUserid());
        dto.setUsername(user.getUsername());
        dto.setRol(user.getRole().name());
        dto.setActive(user.getActive());

        return dto;

    }

    public static User convertirEntidad(UserRequestDto request) {

        User user = new User();

        user.setUsername(request.getUsername());
        user.setPassword(request.getPassword());
        user.setRole(request.getRole());
        user.setActive(request.getActive());

        return user;

    }

}