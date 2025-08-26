package com.mobileCafe.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Data
public class VerificationCode {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    private String otp;

    @Column(nullable = false)
    private String email;

    @OneToOne
    private User user;

    @OneToOne
    private Seller seller;


}
