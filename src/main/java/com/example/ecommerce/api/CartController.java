package com.example.ecommerce.api;

import com.example.ecommerce.api.dto.AddToCartRequest;
import com.example.ecommerce.api.dto.UpdateCartItemRequest;
import com.example.ecommerce.cart.Cart;
import com.example.ecommerce.security.UserDetailsImpl;
import com.example.ecommerce.service.CartService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/cart")
@RequiredArgsConstructor
public class CartController {
    private final CartService cartService;

    @GetMapping
    public Cart get(@AuthenticationPrincipal UserDetailsImpl user) {
        return cartService.getCart(user.getUser());
    }

    @PostMapping("/add")
    public Cart add(@AuthenticationPrincipal UserDetailsImpl user, @Validated @RequestBody AddToCartRequest req) {
        return cartService.addItem(user.getUser(), req.getProductId(), req.getQuantity());
    }

    @PostMapping("/update")
    public Cart update(@AuthenticationPrincipal UserDetailsImpl user, @Validated @RequestBody UpdateCartItemRequest req) {
        return cartService.updateItem(user.getUser(), req.getItemId(), req.getQuantity());
    }

    @DeleteMapping("/remove/{itemId}")
    public Cart remove(@AuthenticationPrincipal UserDetailsImpl user, @PathVariable Long itemId) {
        return cartService.removeItem(user.getUser(), itemId);
    }

    @DeleteMapping("/clear")
    public void clear(@AuthenticationPrincipal UserDetailsImpl user) { cartService.clear(user.getUser()); }
}
