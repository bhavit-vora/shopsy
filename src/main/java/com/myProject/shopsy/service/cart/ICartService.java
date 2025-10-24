package com.myProject.shopsy.service.cart;

import com.myProject.shopsy.model.Cart;
import com.myProject.shopsy.model.User;

import java.math.BigDecimal;

public interface ICartService {
    Cart getCart(Long id);
    void clearCart(Long id);
    BigDecimal getTotalPrice(Long id);
    Cart initializeNewCart(User user);

    Cart getCartByUserId(Long userId);
}
