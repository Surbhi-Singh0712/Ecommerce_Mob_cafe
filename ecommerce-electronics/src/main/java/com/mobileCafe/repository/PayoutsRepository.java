package com.mobileCafe.repository;
import com.mobileCafe.model.Payouts;
import com.mobileCafe.domain.PayoutsStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PayoutsRepository extends JpaRepository<Payouts,Long> {
    List<Payouts> findPayoutsBySellerId(Long sellerId);
    List<Payouts> findAllByStatus(PayoutsStatus status);
}
