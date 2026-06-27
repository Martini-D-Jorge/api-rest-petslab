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
@Table(name = "products")
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long productid;

    private String productcode;

    private String productname;

    private String description;

    private BigDecimal unitprice;

    private Integer unitsinstock;

    private Boolean active;

    @ManyToOne
    @JoinColumn(name = "categoryid")
    private Category category;

}
