package com.mobileCafe.service;

import com.mobileCafe.model.Cart;
import com.mobileCafe.model.Coupon;
import com.mobileCafe.model.User;

import java.util.List;

public interface CouponService {
    Cart applyCoupon(String code, double orderValue, User user) throws Exception;
    Cart removeCoupon(String code, User user) throws Exception;

    Coupon findCouponById(Long id) throws Exception;
    Coupon createCoupon(Coupon coupon);
    void deleteCoupon(Long id) throws Exception;
    List<Coupon> getAllCoupons();

    Coupon getCouponById(Long couponId);
}
