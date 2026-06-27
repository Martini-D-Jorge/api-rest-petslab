package pe.edu.cibertec.api_rest_petslab.dto;

import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDate;

@Getter
@Setter
public class SaleResponseDto {

    private Long id;

    private LocalDate fecha;

    private BigDecimal subtotal;

    private BigDecimal igv;

    private BigDecimal total;

    private String estado;

    private String cliente;

    private String vendedor;


}

