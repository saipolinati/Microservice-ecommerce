package com.microServicePractice.productService.services;

import com.microServicePractice.productService.models.ProductRequest;
import com.microServicePractice.productService.models.ProductResponse;
import org.springframework.http.ResponseEntity;

public interface ProductService {
    long saveProduct(ProductRequest productRequest);

    ProductResponse getProductById(long productId);

    void reduceQuantityApi(long productId, long quantity);
}
