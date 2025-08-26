package com.mobileCafe.repository;

import com.mobileCafe.model.Order;
import com.mobileCafe.model.OrderItem;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderItemRepository extends JpaRepository<OrderItem,Long> {
}
