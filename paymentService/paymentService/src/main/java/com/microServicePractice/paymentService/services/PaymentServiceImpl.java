package com.microServicePractice.paymentService.services;

import com.microServicePractice.paymentService.entities.TransactionDetails;
import com.microServicePractice.paymentService.models.PaymentRequest;
import com.microServicePractice.paymentService.models.PaymentResponse;
import com.microServicePractice.paymentService.repositories.PaymentRepository;
import com.netflix.discovery.converters.Auto;
import lombok.extern.log4j.Log4j2;
import org.hibernate.Transaction;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.Instant;
@Service
@Log4j2
public class PaymentServiceImpl implements PaymentService{
    @Autowired
    private PaymentRepository paymentRepository;
    @Override
    public long doPayment(PaymentRequest paymentRequest) {
        log.info("calling payment Service");
        TransactionDetails transactionDetails=TransactionDetails.builder()
                .paymentDate(Instant.now())
                .paymentMode(paymentRequest.getPaymentMode().name())
                .paymentStatus("SUCCESS")
                .orderId(paymentRequest.getOrderId())
                .referenceNumber(paymentRequest.getReferenceNumber())
                .amount(paymentRequest.getAmount())
                .build();

        paymentRepository.save(transactionDetails);

        log.info("transaction completed with Id->{}",transactionDetails.getId());
        return transactionDetails.getId();
    }

    @Override
    public PaymentResponse getPaymentDetailsByOrderId(long orderId) {
       TransactionDetails transactionDetails=paymentRepository.findByOrderId(orderId);
        PaymentResponse paymentResponse=PaymentResponse.builder()
                .id(transactionDetails.getId())
                .orderId(transactionDetails.getOrderId())
                .amount(transactionDetails.getAmount())
                .paymentStatus(transactionDetails.getPaymentStatus())
                .paymentMode(transactionDetails.getPaymentMode())
                .paymentDate(transactionDetails.getPaymentDate())
                .referenceNumber(transactionDetails.getReferenceNumber())
                .build();
        return paymentResponse;

    }
}
