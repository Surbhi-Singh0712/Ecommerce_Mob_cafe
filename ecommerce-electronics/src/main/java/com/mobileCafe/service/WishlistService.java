package com.mobileCafe.service;

import com.mobileCafe.model.Product;
import com.mobileCafe.model.User;
import com.mobileCafe.model.Wishlist;

public interface WishlistService {
    Wishlist createWishlist(User user);
    Wishlist getWishlistByUserId(User user);
    Wishlist addProductToWishlist(User user, Product product);
}
