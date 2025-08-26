package com.mobileCafe.model;

import com.mobileCafe.domain.PaymentMethod;
import com.mobileCafe.domain.PaymentOrderStatus;
import jakarta.persistence.*;
import lombok.*;

import java.util.HashSet;
import java.util.Set;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode
public class PaymentOrder {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;
    private Long amount;

    private PaymentOrderStatus status=PaymentOrderStatus.PENDING;
    private PaymentMethod paymentMethod;
    private String paymentLinkID;

    @ManyToOne
    private User user;

    @OneToMany
    private Set<Order> orders=new HashSet<>();

}
