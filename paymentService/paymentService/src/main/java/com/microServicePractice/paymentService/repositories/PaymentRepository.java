package com.microServicePractice.paymentService.repositories;

import com.microServicePractice.paymentService.entities.TransactionDetails;
import com.microServicePractice.paymentService.models.PaymentResponse;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PaymentRepository extends JpaRepository<TransactionDetails,Long> {
    TransactionDetails findByOrderId(long orderId);
}
