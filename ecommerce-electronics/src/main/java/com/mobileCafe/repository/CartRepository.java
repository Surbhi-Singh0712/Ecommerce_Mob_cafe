package com.mobileCafe.repository;

import com.mobileCafe.model.Cart;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CartRepository extends JpaRepository<Cart,Long> {
Cart findByUserId(Long id);

}
