package pe.edu.cibertec.api_rest_petslab.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CustomerRequestDto {

    private String razonSocial;

    private String ruc;

    private String email;

    private String phone;

    private String address;

    private Boolean active;

}