package com.microServicePractice.productService.controllers;

import com.microServicePractice.productService.models.ProductRequest;
import com.microServicePractice.productService.models.ProductResponse;
import com.microServicePractice.productService.services.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/product")
public class ProductController {
    @Autowired
    public ProductService productService;
    @PostMapping("createProduct")
    public ResponseEntity<Long> createProduct(@RequestBody ProductRequest productRequest){
        long productId= productService.saveProduct(productRequest);
        return new ResponseEntity<>(productId, HttpStatus.CREATED);

    }

    @GetMapping("{productId}")
    public ResponseEntity<ProductResponse> getProductById(@PathVariable long productId){
        ProductResponse productResponse=productService.getProductById(productId);
        return new ResponseEntity<>(productResponse,HttpStatus.OK);

    }
    @PutMapping("/reduceQuantity/{id}")
    public ResponseEntity<Void> reduceQuantityApi(@PathVariable("id") long productId,@RequestParam long quantity){
            productService.reduceQuantityApi(productId,quantity);
            return new ResponseEntity<>(HttpStatus.OK);
    }
}
