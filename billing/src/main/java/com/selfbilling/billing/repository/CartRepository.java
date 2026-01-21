package com.selfbilling.billing.repository;

import com.selfbilling.billing.entity.Cart;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CartRepository extends JpaRepository<Cart, Long> {
}
