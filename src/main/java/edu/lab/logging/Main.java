package edu.lab.logging;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Main {
    private static final Logger log = LoggerFactory.getLogger(Main.class);

    public static void main(String[] args) {
        OrderService service = new OrderService();
        service.placeOrder("A-1", "C-7", 250.0);
        service.processPayment("A-1", "4111222233331234");
        try {
            service.placeOrder("A-2", "C-7", -10.0);
        } catch (IllegalArgumentException e) {
            log.error("Order {} failed", "A-2", e);
        }
    }
}