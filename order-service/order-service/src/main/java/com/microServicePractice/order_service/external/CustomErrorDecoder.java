package com.microServicePractice.order_service.external;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.microServicePractice.order_service.external.response.ErrorResponse;
import feign.Response;
import feign.codec.ErrorDecoder;
import lombok.extern.log4j.Log4j2;
import org.springframework.boot.autoconfigure.integration.IntegrationProperties;

import java.io.IOException;

@Log4j2
public class CustomErrorDecoder implements ErrorDecoder {
    @Override
    public Exception decode(String s, Response response) {
        ObjectMapper objectMapper=new ObjectMapper();
        log.info("response url->{}",response.request().url());
        log.info("response header->{}",response.request().headers());
        try {
            ErrorResponse errorResponse=objectMapper.readValue(response.body().asInputStream(), ErrorResponse.class);
            return new CustomException(errorResponse.getErrorMessage(),errorResponse.getErrorCode(),response.status() );
        } catch (IOException e) {
            throw new CustomException("Internal Server error","INTERNAL_SERVER_ERROR",500);
        }
       // return null;
    }
}
