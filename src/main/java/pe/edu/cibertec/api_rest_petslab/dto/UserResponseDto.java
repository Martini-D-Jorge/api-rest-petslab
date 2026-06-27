package pe.edu.cibertec.api_rest_petslab.dto;

import lombok.*;

@Getter
@Setter
public class UserResponseDto {

    private Long id;

    private String username;

    private String rol;

    private Boolean active;

}

