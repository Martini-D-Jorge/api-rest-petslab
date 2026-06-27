package pe.edu.cibertec.api_rest_petslab.util;

import lombok.NoArgsConstructor;
import pe.edu.cibertec.api_rest_petslab.dto.SaleResponseDto;
import pe.edu.cibertec.api_rest_petslab.model.Sale;

@NoArgsConstructor
public final class SaleMapperConfig {

    public static SaleResponseDto convertirDto(Sale sale) {

        SaleResponseDto dto = new SaleResponseDto();

        dto.setId(sale.getSaleid());
        dto.setFecha(sale.getSaledate());
        dto.setSubtotal(sale.getSubtotal());
        dto.setIgv(sale.getIgv());
        dto.setTotal(sale.getTotal());
        dto.setEstado(sale.getStatus().name());

        if (sale.getCustomer() != null) {
            dto.setCliente(sale.getCustomer().getBusinessname());
        }

        if (sale.getUser() != null) {
            dto.setVendedor(sale.getUser().getUsername());
        }

        return dto;

    }

}