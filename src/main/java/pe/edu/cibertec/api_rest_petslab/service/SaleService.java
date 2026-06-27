package pe.edu.cibertec.api_rest_petslab.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pe.edu.cibertec.api_rest_petslab.dto.SaleItemRequestDto;
import pe.edu.cibertec.api_rest_petslab.dto.SaleRequestDto;
import pe.edu.cibertec.api_rest_petslab.dto.SaleResponseDto;
import pe.edu.cibertec.api_rest_petslab.exception.ResourceNotFoundException;
import pe.edu.cibertec.api_rest_petslab.exception.StockException;
import pe.edu.cibertec.api_rest_petslab.model.*;
import pe.edu.cibertec.api_rest_petslab.repository.*;
import pe.edu.cibertec.api_rest_petslab.util.SaleMapperConfig;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@RequiredArgsConstructor
@Service
public class SaleService {

    private final SaleRepository saleRepository;
    private final SaleDetailRepository saleDetailRepository;
    private final CustomerRepository customerRepository;
    private final UserRepository userRepository;
    private final ProductRepository productRepository;

    public List<SaleResponseDto> findAll() {

        return saleRepository.findAll()
                .stream()
                .map(SaleMapperConfig::convertirDto)
                .toList();

    }

    public SaleResponseDto findById(Long id) {

        Sale sale = saleRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Venta no encontrada."));

        return SaleMapperConfig.convertirDto(sale);

    }

    @Transactional
    public SaleResponseDto save(SaleRequestDto request) {

        Customer customer = customerRepository.findById(request.getCustomerid())
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Cliente no encontrado."));

        User user = userRepository.findById(request.getUserid())
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Usuario no encontrado."));

        Sale sale = new Sale();

        sale.setCustomer(customer);
        sale.setUser(user);

        sale.setSaledate(LocalDate.now());

        sale.setSubtotal(BigDecimal.ZERO);
        sale.setIgv(BigDecimal.ZERO);
        sale.setTotal(BigDecimal.ZERO);

        sale.setStatus(SaleStatus.CONFIRMADA);

        sale = saleRepository.save(sale);

        BigDecimal subtotal = BigDecimal.ZERO;

        for (SaleItemRequestDto item : request.getDetalles()) {

            Product product = productRepository.findById(item.getProductid())
                    .orElseThrow(() ->
                            new ResourceNotFoundException(
                                    "Producto no encontrado."));

            if (product.getUnitsinstock() < item.getQuantity()) {
                throw new StockException(
                        "Stock insuficiente para el producto: "
                                + product.getProductname());
            }

            SaleDetail detail = new SaleDetail();

            detail.setSale(sale);

            detail.setProduct(product);

            detail.setQuantity(item.getQuantity());

            detail.setUnitprice(product.getUnitprice());

            detail.setSubtotal(
                    product.getUnitprice()
                            .multiply(BigDecimal.valueOf(item.getQuantity())));

            subtotal = subtotal.add(detail.getSubtotal());

            saleDetailRepository.save(detail);

            product.setUnitsinstock(
                    product.getUnitsinstock() - item.getQuantity());

            productRepository.save(product);

        }

        BigDecimal igv = subtotal.multiply(new BigDecimal("0.18"));

        BigDecimal total = subtotal.add(igv);

        sale.setSubtotal(subtotal);
        sale.setIgv(igv);
        sale.setTotal(total);

        sale = saleRepository.save(sale);

        return SaleMapperConfig.convertirDto(sale);

    }

    public void delete(Long id) {

        Sale sale = saleRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Venta no encontrada."));

        saleRepository.delete(sale);

    }

}