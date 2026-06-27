package pe.edu.cibertec.api_rest_petslab.dto;

import lombok.Getter;
import lombok.Setter;
import pe.edu.cibertec.api_rest_petslab.model.Role;

@Getter
@Setter
public class UserRequestDto {

    private String username;

    private String password;

    private Role role;

    private Boolean active;

}