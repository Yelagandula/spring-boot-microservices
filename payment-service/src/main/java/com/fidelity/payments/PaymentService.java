package com.fidelity.payments;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class PaymentService {

    @KafkaListener(topics = "order-events", groupId = "payment-group")
    public void handleOrderEvent(OrderEvent event) {
        if (event.getType() == OrderEventType.CREATED) {
            processPayment(event.getOrderId());
        }
    }

    @CircuitBreaker(name = "payment-gateway", fallbackMethod = "fallbackPayment")
    public PaymentResult processPayment(String orderId) {
        return paymentGateway.charge(orderId);
    }

    public PaymentResult fallbackPayment(String orderId, Exception ex) {
        return PaymentResult.failed("Payment gateway unavailable");
    }
}
