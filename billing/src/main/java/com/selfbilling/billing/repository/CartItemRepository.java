package com.selfbilling.billing.repository;

import com.selfbilling.billing.entity.CartItem;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CartItemRepository extends JpaRepository<CartItem, Long> {
}
