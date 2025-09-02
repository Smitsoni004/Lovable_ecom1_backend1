package com.example.ecommerce.api;

import com.example.ecommerce.api.dto.PlaceOrderRequest;
import com.example.ecommerce.order.CustomerOrder;
import com.example.ecommerce.security.UserDetailsImpl;
import com.example.ecommerce.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/orders")
@RequiredArgsConstructor
public class OrderController {
    private final OrderService orderService;

    @PostMapping("/place")
    public CustomerOrder place(@RequestBody PlaceOrderRequest req, @org.springframework.security.core.annotation.AuthenticationPrincipal UserDetailsImpl user) {
        return orderService.placeOrder(user.getUser(), req.getShippingAddress(), req.getPaymentId());
    }

    @GetMapping("/me")
    public List<CustomerOrder> myOrders(@org.springframework.security.core.annotation.AuthenticationPrincipal UserDetailsImpl user) {
        return orderService.myOrders(user.getUser());
    }
}
