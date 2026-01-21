package com.selfbilling.billing.controller;

import com.selfbilling.billing.entity.Cart;
import com.selfbilling.billing.service.CartService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/cart")
public class CartController {

    private final CartService cartService;

    public CartController(CartService cartService) {
        this.cartService = cartService;
    }

    @PostMapping("/create")
    public Cart createCart() {
        return cartService.createCart();
    }

    @PostMapping("/{cartId}/scan/{barcode}")
    public Cart scanProduct(@PathVariable Long cartId,
                            @PathVariable String barcode) {
        return cartService.addProduct(cartId, barcode);
    }
}
