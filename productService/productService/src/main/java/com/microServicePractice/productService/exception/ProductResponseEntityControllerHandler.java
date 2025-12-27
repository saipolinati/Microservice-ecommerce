package com.microServicePractice.productService.exception;

import com.microServicePractice.productService.models.ErrorResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;
@ControllerAdvice
public class ProductResponseEntityControllerHandler extends ResponseEntityExceptionHandler {
    @ExceptionHandler(ProductServiceCustomException.class)
    public ResponseEntity<ErrorResponse> handleProductServiceException(ProductServiceCustomException prodException){
        return new ResponseEntity<>(new ErrorResponse().builder()

                .errorMessage(prodException.getMessage())
                .errorCode(prodException.getErrorCode()).build(),HttpStatus.NOT_FOUND );
    }
}
