package com.example.ecommerce.service;

import com.example.ecommerce.cart.Cart;
import com.example.ecommerce.cart.CartItem;
import com.example.ecommerce.cart.CartRepository;
import com.example.ecommerce.catalog.Product;
import com.example.ecommerce.catalog.ProductRepository;
import com.example.ecommerce.user.User;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class CartService {
    private final CartRepository cartRepository;
    private final ProductRepository productRepository;

    private Cart getOrCreate(User user) {
        return cartRepository.findByUser(user).orElseGet(() -> {
            Cart c = Cart.builder().user(user).build();
            return cartRepository.save(c);
        });
    }

    @Transactional
    public Cart addItem(User user, Long productId, int qty) {
        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new IllegalArgumentException("Product not found"));
        if (qty <= 0) throw new IllegalArgumentException("Quantity must be > 0");

        Cart cart = getOrCreate(user);
        // check if item exists
        CartItem existing = cart.getItems().stream()
                .filter(i -> i.getProduct().getId().equals(productId))
                .findFirst().orElse(null);
        if (existing == null) {
            CartItem item = CartItem.builder().cart(cart).product(product).quantity(qty).build();
            cart.getItems().add(item);
        } else {
            existing.setQuantity(existing.getQuantity() + qty);
        }
        return cartRepository.save(cart);
    }

    public Cart getCart(User user) { return getOrCreate(user); }

    @Transactional
    public Cart updateItem(User user, Long itemId, int qty) {
        Cart cart = getOrCreate(user);
        CartItem item = cart.getItems().stream().filter(i -> i.getId().equals(itemId)).findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Item not found"));
        if (qty <= 0) throw new IllegalArgumentException("Quantity must be > 0");
        item.setQuantity(qty);
        return cartRepository.save(cart);
    }

    @Transactional
    public Cart removeItem(User user, Long itemId) {
        Cart cart = getOrCreate(user);
        cart.getItems().removeIf(i -> i.getId().equals(itemId));
        return cartRepository.save(cart);
    }

    @Transactional
    public void clear(User user) {
        Cart cart = getOrCreate(user);
        cart.getItems().clear();
        cartRepository.save(cart);
    }
}
