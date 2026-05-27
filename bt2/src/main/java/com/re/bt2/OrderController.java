package com.re.bt2;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.UUID;

@RestController
@RequestMapping("/api/v1/orders")
public class OrderController {

    @PostMapping
    public Order createOrder(@RequestBody CreateOrderRequest request) {
        return new Order(
                UUID.randomUUID().toString(),
                request.customerName(),
                request.address(),
                request.productId(),
                request.quantity()
        );
    }

    public record CreateOrderRequest(String customerName, String address, String productId, int quantity) {
    }

    public record Order(String orderId, String customerName, String address, String productId, int quantity) {
    }
}
