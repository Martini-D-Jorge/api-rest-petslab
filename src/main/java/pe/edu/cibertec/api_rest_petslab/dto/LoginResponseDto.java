package pe.edu.cibertec.api_rest_petslab.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class LoginResponseDto {

    private String username;

    private String role;

    private String message;

}

