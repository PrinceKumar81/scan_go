package com.selfbilling.billing.service;

import com.selfbilling.billing.entity.Product;
import com.selfbilling.billing.repository.ProductRepository;
import org.springframework.stereotype.Service;

@Service
public class ProductService {

    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public Product getByBarcode(String barcode) {
        return productRepository.findByBarcodeNumber(barcode)
                .orElseThrow(() -> new RuntimeException("Product not found"));
    }

    public Product save(Product product) {
        return productRepository.save(product);
    }
}
