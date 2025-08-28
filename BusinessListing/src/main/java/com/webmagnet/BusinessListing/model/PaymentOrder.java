package com.webmagnet.BusinessListing.model;

import com.webmagnet.BusinessListing.domain.PaymentMethod;
import com.webmagnet.BusinessListing.domain.PaymentOrderStatus;
import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.util.HashSet;
import java.util.Set;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@EqualsAndHashCode
public class PaymentOrder {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Use BigDecimal for currency to avoid precision loss
    @Column(nullable = false)
    private BigDecimal amount;

    @Enumerated(EnumType.STRING)
    private PaymentOrderStatus status = PaymentOrderStatus.PENDING;

    @Enumerated(EnumType.STRING)
    private PaymentMethod paymentMethod;

    private String paymentLinkId;

    @ManyToOne(optional = false)
    private User user;

    // If one PaymentOrder can contain multiple Orders
    @OneToMany
    private Set<Order> orders = new HashSet<>();
}
