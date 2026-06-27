package pe.edu.cibertec.api_rest_petslab.dto;

import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class SaleRequestDto {

    private Long customerid;

    private Long userid;

    private List<SaleItemRequestDto> detalles;

}