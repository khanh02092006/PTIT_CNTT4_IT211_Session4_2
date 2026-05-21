package org.example.bai2;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.annotation.*;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1")
public class OrderController {

    @Data
    @AllArgsConstructor
    static class Order {
        private String orderId;
        private String customerName;
        private String address;
        private String productId;
        private int quantity;
    }

    @Data
    @NoArgsConstructor
    static class OrderRequest {
        private String customerName;
        private String address;
        private String productId;
        private int quantity;
    }

    @PostMapping("/orders")
    @ResponseStatus(HttpStatus.CREATED)
    public Order createOrder(@RequestBody OrderRequest request) {
        return new Order(
                UUID.randomUUID().toString(),
                request.getCustomerName(),
                request.getAddress(),
                request.getProductId(),
                request.getQuantity()
        );
    }
}
