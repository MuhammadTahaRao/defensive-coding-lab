package edu.lab.logging;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.slf4j.MDC;

public class OrderService {
    private static final Logger log = LoggerFactory.getLogger(OrderService.class);

    public double placeOrder(String orderId, String customerId, double amount) {
        MDC.put("orderId", orderId);
        try {
            log.debug("placeOrder called: orderId={}, amount={}", orderId, amount);
            if (amount <= 0) {
                log.warn("Rejected order {}: non-positive amount {}", orderId, amount);
                throw new IllegalArgumentException("amount must be positive");
            }
            double total = amount > 200 ? amount * 0.9 : amount;
            log.info("Order {} placed for customer {}, total={}", orderId, customerId, total);
            return total;
        } finally {
            MDC.clear();
        }
    }

    public void processPayment(String orderId, String cardNumber) {
        MDC.put("orderId", orderId);
        try {
            log.info("Processing payment for order {} using card {}", orderId, maskCard(cardNumber));
        } finally {
            MDC.clear();
        }
    }

    public String maskCard(String number) {
        if (number == null || number.length() < 4) {
            return "****";
        }
        return "*".repeat(number.length() - 4) + number.substring(number.length() - 4);
    }
}