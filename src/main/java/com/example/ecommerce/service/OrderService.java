package com.example.ecommerce.service;

import com.example.ecommerce.cart.Cart;
import com.example.ecommerce.cart.CartItem;
import com.example.ecommerce.cart.CartRepository;
import com.example.ecommerce.order.*;
import com.example.ecommerce.user.User;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.util.List;

@Service
@RequiredArgsConstructor
public class OrderService {
    private final OrderRepository orderRepository;
    private final CartRepository cartRepository;

    @Transactional
    public CustomerOrder placeOrder(User user, String shippingAddress, String paymentId) {
        Cart cart = cartRepository.findByUser(user).orElseThrow(() -> new IllegalArgumentException("Cart not found"));
        if (cart.getItems().isEmpty()) throw new IllegalStateException("Cart is empty");

        CustomerOrder order = CustomerOrder.builder()
                .user(user)
                .createdAt(Instant.now())
                .status(OrderStatus.CREATED)
                .shippingAddress(shippingAddress)
                .paymentId(paymentId)
                .build();

        double total = 0.0;
        for (CartItem ci : cart.getItems()) {
            OrderItem oi = OrderItem.builder()
                    .order(order)
                    .product(ci.getProduct())
                    .quantity(ci.getQuantity())
                    .price(ci.getProduct().getPrice())
                    .build();
            order.getItems().add(oi);
            total += oi.getPrice() * oi.getQuantity();
        }
        order.setTotal(total);
        CustomerOrder saved = orderRepository.save(order);

        // clear cart
        cart.getItems().clear();
        cartRepository.save(cart);

        return saved;
    }

    public List<CustomerOrder> myOrders(User user) {
        return orderRepository.findByUser(user);
    }
}
