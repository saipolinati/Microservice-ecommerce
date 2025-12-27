package com.microServicePractice.order_service.external.config;

import com.microServicePractice.order_service.external.CustomException;
import com.microServicePractice.order_service.external.response.ErrorResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

@ControllerAdvice
public class ProductResponseEntityControllerHandler extends ResponseEntityExceptionHandler {
    @ExceptionHandler(CustomException.class)
    public ResponseEntity<ErrorResponse> handleProductServiceException(CustomException custException){
        return new ResponseEntity<>(new ErrorResponse().builder()

                .errorMessage(custException.getMessage())
                .errorCode(custException.getErrorCode()).build(),HttpStatus.valueOf(custException.getStatus()) );
    }
}
