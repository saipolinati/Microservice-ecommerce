package com.microServicePractice.order_service.services;

import com.microServicePractice.order_service.external.response.OrderResponse;
import com.microServicePractice.order_service.models.OrderRequest;
import lombok.extern.log4j.Log4j2;
import org.springframework.stereotype.Service;


public interface OrderService {
    long placeOrder(OrderRequest orderRequest);

    OrderResponse getOrderDetails(long orderId);
}
