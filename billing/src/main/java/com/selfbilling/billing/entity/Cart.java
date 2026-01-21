package com.selfbilling.billing.entity;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.util.List;

@Entity
@Table(name = "carts")
@Getter
@Setter
@NoArgsConstructor
public class Cart {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long cartId;
@Column(precision = 10, scale = 2)
private BigDecimal subtotal = BigDecimal.ZERO;

@Column(precision = 10, scale = 2)
private BigDecimal totalTax = BigDecimal.ZERO;

@Column(precision = 10, scale = 2)
private BigDecimal totalAmount = BigDecimal.ZERO;

    @OneToMany(mappedBy = "cart", cascade = CascadeType.ALL)
    private List<CartItem> items;
}
