package com.microServicePractice.paymentService.services;

import com.microServicePractice.paymentService.models.PaymentRequest;
import com.microServicePractice.paymentService.models.PaymentResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;


public interface PaymentService {
    long doPayment(PaymentRequest paymentRequest);

    PaymentResponse getPaymentDetailsByOrderId(long orderId);
}
