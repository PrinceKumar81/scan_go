package com.selfbilling.billing.entity;

import java.math.BigDecimal;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "products")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long productId;

    @Column(nullable = false, unique = true)
    private String barcodeNumber;

    private String name;
    private String brand;
    private String category;
    private Integer weightGrams;

    @Column(precision = 10, scale = 2)
private BigDecimal mrp;

@Column(precision = 5, scale = 2)
private BigDecimal gstPercent;

    private String productImageUrl;
    private Boolean isActive = true;
}
