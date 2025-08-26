package com.mobileCafe.service;

import com.mobileCafe.model.CartItem;
import com.mobileCafe.model.Cart;
import com.mobileCafe.model.Product;

public interface CartItemsService {
    public CartItem updateCartItem(Long userId, Long id, CartItem cartItem ) throws Exception;

    public void removeCartItem(Long userId,Long cartItemId) throws Exception;

    public CartItem findCartItemById(Long  id) throws Exception;
}
