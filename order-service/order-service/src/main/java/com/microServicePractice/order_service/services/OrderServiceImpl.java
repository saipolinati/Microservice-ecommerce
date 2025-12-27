package com.microServicePractice.order_service.services;

import com.microServicePractice.order_service.entities.Order;
import com.microServicePractice.order_service.external.CustomException;
import com.microServicePractice.order_service.external.PaymentRequest;
import com.microServicePractice.order_service.external.PaymentService;
import com.microServicePractice.order_service.external.ProductService;
import com.microServicePractice.order_service.external.response.OrderResponse;
import com.microServicePractice.order_service.external.response.PaymentResponse;
import com.microServicePractice.order_service.external.response.ProductResponse;
import com.microServicePractice.order_service.models.OrderRequest;
import com.microServicePractice.order_service.repositories.OrderRepository;
import lombok.extern.log4j.Log4j2;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.time.Instant;

@Service
@Log4j2
public class OrderServiceImpl implements OrderService{
    @Autowired
    private OrderRepository orderRepository;
    @Autowired
    private ProductService productService;
    @Autowired
    private PaymentService paymentService;
    @Autowired
    private RestTemplate restTemplate;
    @Override
    public long placeOrder(OrderRequest orderRequest) {

        log.info("calling productService");
        productService.reduceQuantityApi(orderRequest.getProductId(),orderRequest.getQuantity());
        log.info("placing order...{}",orderRequest);
        Order order=Order.builder()
                .amount(orderRequest.getTotalAmount())
                .orderStatus("CREATED")
                .orderDate(Instant.now())
                .productId(orderRequest.getProductId())
                .quantity(orderRequest.getQuantity())
                .build();
        order=orderRepository.save(order);

        log.info("calling payment Service to complete the payment");
        PaymentRequest paymentRequest=PaymentRequest.builder()
                .amount(orderRequest.getTotalAmount())
                .paymentMode(orderRequest.getPaymentMode())
                .orderId(orderRequest.getProductId())
                .build();

        String orderStatus=null;
        try{
            paymentService.doPayment(paymentRequest);
            log.info("order payment successfully done");
            orderStatus="PLACED";
        }catch (Exception e){
            log.info("order payment failed");
            orderStatus="PAYMENT_FAILED";
        }
        order.setOrderStatus(orderStatus);
        orderRepository.save(order);
        log.info("order placed successfully");
        return order.getId();
    }

    @Override
    public OrderResponse getOrderDetails(long orderId) {
        log.info("get Order details ->{}",orderId);
        Order order=
                orderRepository.findById(orderId).orElseThrow(()->new CustomException("Order not found","NOT_FOUND", HttpStatus.NOT_FOUND.value()));
        ProductResponse productResponse=restTemplate.getForObject("http://PRODUCT-SERVICE/product/"+order.getProductId(),
                                        ProductResponse.class);
        OrderResponse.ProductDetails productDetails=OrderResponse.ProductDetails.builder()
                .productName(productResponse.getProductName())
                .productId(productResponse.getProductId())
                .stock(productResponse.getStock())
                .quantity(productResponse.getQuantity())
                .build();

        PaymentResponse paymentResponse=restTemplate.getForObject("http://PAYMENT-SERVICE/payment/order/"+order.getId(),PaymentResponse.class);
        OrderResponse.PaymentDetails paymentDetails=OrderResponse.PaymentDetails.builder()
                .id(paymentResponse.getId())
                .orderId(paymentResponse.getOrderId())
                .paymentDate(paymentResponse.getPaymentDate())
                .paymentStatus(paymentResponse.getPaymentStatus())
                .paymentMode(paymentResponse.getPaymentMode())
                .referenceNumber(paymentResponse.getReferenceNumber())
                .amount(paymentResponse.getAmount())
                .build();
        OrderResponse orderResponse=
                OrderResponse.builder()
                        .amount(order.getAmount())
                        .orderDate(order.getOrderDate())
                        .orderId(order.getId())
                        .orderStatus(order.getOrderStatus())
                        .productDetails(productDetails)
                        .paymentDetails(paymentDetails)
                        .build();
        return orderResponse;
    }
}
