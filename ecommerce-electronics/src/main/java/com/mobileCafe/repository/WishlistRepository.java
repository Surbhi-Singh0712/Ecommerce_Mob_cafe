package com.mobileCafe.repository;

import com.mobileCafe.model.Wishlist;
import org.springframework.data.jpa.repository.JpaRepository;

public interface WishlistRepository extends JpaRepository<Wishlist,Long> {
  Wishlist findByUserId(Long userId);
}
