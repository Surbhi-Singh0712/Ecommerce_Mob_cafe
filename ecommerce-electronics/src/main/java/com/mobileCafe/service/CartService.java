package com.mobileCafe.service;

import com.mobileCafe.exception.ProductException;
import com.mobileCafe.model.Cart;
import com.mobileCafe.model.CartItem;
import com.mobileCafe.model.Product;
import com.mobileCafe.model.User;

public interface CartService {
    public CartItem addCartItem(User user,
                                Product product,
                                String size,
                                int quantity
                             ) throws ProductException;

    public Cart findUserCart(User user);
}
