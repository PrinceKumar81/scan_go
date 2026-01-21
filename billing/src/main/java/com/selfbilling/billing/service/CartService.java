package com.selfbilling.billing.service;

import com.selfbilling.billing.entity.*;
import com.selfbilling.billing.repository.*;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
public class CartService {

    private final CartRepository cartRepository;
    private final CartItemRepository cartItemRepository;
    private final ProductRepository productRepository;

    public CartService(CartRepository cartRepository,
                       CartItemRepository cartItemRepository,
                       ProductRepository productRepository) {
        this.cartRepository = cartRepository;
        this.cartItemRepository = cartItemRepository;
        this.productRepository = productRepository;
    }

    public Cart createCart() {
        return cartRepository.save(new Cart());
    }

    public Cart addProduct(Long cartId, String barcode) {

        Cart cart = cartRepository.findById(cartId)
                .orElseThrow(() -> new RuntimeException("Cart not found"));

        Product product = productRepository.findByBarcodeNumber(barcode)
                .orElseThrow(() -> new RuntimeException("Product not found"));

        // ---------- PRICE VALUES ----------
        BigDecimal price = product.getMrp();          // DECIMAL
        BigDecimal gstPercent = product.getGstPercent(); // DECIMAL

        // tax = price * gst / 100
        BigDecimal tax = price
                .multiply(gstPercent)
                .divide(BigDecimal.valueOf(100));

        // ---------- SAVE CART ITEM ----------
        CartItem item = new CartItem();
        item.setCart(cart);
        item.setProduct(product);
        item.setQuantity(1);
        item.setUnitPrice(price);

        cartItemRepository.save(item);

        // ---------- UPDATE CART TOTALS ----------
        cart.setSubtotal(cart.getSubtotal().add(price));
        cart.setTotalTax(cart.getTotalTax().add(tax));
        cart.setTotalAmount(cart.getSubtotal().add(cart.getTotalTax()));

        return cartRepository.save(cart);
    }
}
