package com.mobileCafe.controller;

import com.mobileCafe.service.CartItemsService;
import com.mobileCafe.service.UserService;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/cart_items")
public class CartItemController {
    private CartItemsService cartItemsService;
    private UserService userService;

    public CartItemController(CartItemsService cartItemsService, UserService userService){
        this.cartItemsService=cartItemsService;
        this.userService=userService;
    }
}
