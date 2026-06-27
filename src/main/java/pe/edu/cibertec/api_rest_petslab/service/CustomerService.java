package pe.edu.cibertec.api_rest_petslab.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import pe.edu.cibertec.api_rest_petslab.dto.CustomerRequestDto;
import pe.edu.cibertec.api_rest_petslab.dto.CustomerResponseDto;
import pe.edu.cibertec.api_rest_petslab.exception.ResourceNotFoundException;
import pe.edu.cibertec.api_rest_petslab.model.Customer;
import pe.edu.cibertec.api_rest_petslab.repository.CustomerRepository;
import pe.edu.cibertec.api_rest_petslab.util.CustomerMapperConfig;

import java.util.List;

@RequiredArgsConstructor
@Service
public class CustomerService {

    private final CustomerRepository customerRepository;

    public List<CustomerResponseDto> findAll() {

        return customerRepository.findAll()
                .stream()
                .map(CustomerMapperConfig::convertirDto)
                .toList();

    }

    public CustomerResponseDto findById(Long id) {

        Customer customer = customerRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Cliente no encontrado."));

        return CustomerMapperConfig.convertirDto(customer);

    }

    public CustomerResponseDto save(CustomerRequestDto request) {

        Customer customer = CustomerMapperConfig.convertirEntidad(request);

        customer = customerRepository.save(customer);

        return CustomerMapperConfig.convertirDto(customer);

    }

    public CustomerResponseDto update(Long id, CustomerRequestDto request) {

        Customer customer = customerRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Cliente no encontrado."));

        customer.setBusinessname(request.getRazonSocial());
        customer.setRuc(request.getRuc());
        customer.setEmail(request.getEmail());
        customer.setPhone(request.getPhone());
        customer.setAddress(request.getAddress());
        customer.setActive(request.getActive());

        customer = customerRepository.save(customer);

        return CustomerMapperConfig.convertirDto(customer);

    }

    public void delete(Long id) {

        Customer customer = customerRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Cliente no encontrado."));

        customerRepository.delete(customer);

    }

}