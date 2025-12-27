package com.microServicePractice.productService.services;

import com.microServicePractice.productService.entities.Product;
import com.microServicePractice.productService.exception.ProductServiceCustomException;
import com.microServicePractice.productService.models.ProductRequest;
import com.microServicePractice.productService.models.ProductResponse;
import com.microServicePractice.productService.repositories.ProductRepository;
import lombok.extern.log4j.Log4j2;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

@Service
@Log4j2
public class ProductServiceImpl implements ProductService{
    @Autowired
    public ProductRepository productRepo;
    @Override
    public long saveProduct(ProductRequest productRequest) {
        log.info("product is creating..");
        Product product=
                Product.builder().productName(productRequest.getProductName())
                        .price(productRequest.getPrice())
                        .quantity(productRequest.getQuantity()).build();
        Product product1=productRepo.save(product);
        return product1.getProductId();
    }

    @Override
    public ProductResponse getProductById(long productId) {
        log.info("get the product...");
        Product product=productRepo.findById(productId).orElseThrow(()->new ProductServiceCustomException("product with give Id is not exists..","PRODUCT_NOT_FOUND"));
        ProductResponse productResponse=new ProductResponse();
        BeanUtils.copyProperties(product,productResponse);
        return productResponse;
    }

    @Override
    public void reduceQuantityApi(long productId, long quantity) {
        log.info("reduce the quantity={} of product={} ",productId,quantity);
        Product product=productRepo.findById(productId).orElseThrow(()->new ProductServiceCustomException("product does not extist...","PRODUCT NOT FOUND"));
        if(product.getQuantity()<quantity){
            throw new ProductServiceCustomException("sufficient quantity of this product is not available","INSUFFICIENT_QUANTIY");
        }
        product.setQuantity(product.getQuantity()-quantity);
        productRepo.save(product);

    }


}
