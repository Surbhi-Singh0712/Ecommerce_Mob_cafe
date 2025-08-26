package com.mobileCafe.service;


import com.mobileCafe.domain.PaymentMethod;
import com.mobileCafe.model.Order;
import com.mobileCafe.model.PaymentOrder;
import com.mobileCafe.model.User;
import com.razorpay.PaymentLink;
import com.mobileCafe.response.PaymentLinkResponse;

import java.util.Set;

public interface PaymentService {
    PaymentOrder createOrder(User user,
                             Set<Order> orders);

    PaymentOrder getPaymentOrderById(Long id) throws Exception;

    PaymentOrder getPaymentOrderByPaymentId(String paymentId) throws Exception;

    Boolean ProceedPaymentOrder (PaymentOrder paymentOrder,
                                 String paymentId, String paymentLinkId) throws Exception;

    PaymentLink createRazorpayPaymentLink(User user,
                                          Long Amount,
                                          Long orderId) throws Exception;

    String createStripePaymentLink(User user, Long Amount,
                                   Long orderId) throws Exception;

}
