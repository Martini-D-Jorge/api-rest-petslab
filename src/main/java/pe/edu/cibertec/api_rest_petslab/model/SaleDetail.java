package pe.edu.cibertec.api_rest_petslab.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
@Entity
@Table(name = "sale_details")
public class SaleDetail {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long saledetailid;

    private Integer quantity;

    private BigDecimal unitprice;

    private BigDecimal subtotal;

    @ManyToOne
    @JoinColumn(name = "saleid")
    private Sale sale;

    @ManyToOne
    @JoinColumn(name = "productid")
    private Product product;

}

