package pe.edu.cibertec.api_rest_petslab.util;

import lombok.NoArgsConstructor;
import pe.edu.cibertec.api_rest_petslab.dto.CustomerRequestDto;
import pe.edu.cibertec.api_rest_petslab.dto.CustomerResponseDto;
import pe.edu.cibertec.api_rest_petslab.model.Customer;

@NoArgsConstructor
public final class CustomerMapperConfig {

    public static CustomerResponseDto convertirDto(Customer customer) {

        CustomerResponseDto dto = new CustomerResponseDto();

        dto.setId(customer.getCustomerid());
        dto.setRazonSocial(customer.getBusinessname());
        dto.setRuc(customer.getRuc());
        dto.setEmail(customer.getEmail());
        dto.setPhone(customer.getPhone());
        dto.setAddress(customer.getAddress());
        dto.setActive(customer.getActive());

        return dto;

    }

    public static Customer convertirEntidad(CustomerRequestDto request) {

        Customer customer = new Customer();

        customer.setBusinessname(request.getRazonSocial());
        customer.setRuc(request.getRuc());
        customer.setEmail(request.getEmail());
        customer.setPhone(request.getPhone());
        customer.setAddress(request.getAddress());
        customer.setActive(request.getActive());

        return customer;

    }

}