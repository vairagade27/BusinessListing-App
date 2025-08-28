package com.webmagnet.BusinessListing.model;

import com.webmagnet.BusinessListing.domain.OrderStatus;
import com.webmagnet.BusinessListing.domain.PaymentStatus;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "orders")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@EqualsAndHashCode
public class Order {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String orderId;

    @ManyToOne(optional = false)
    private User user;

    @ManyToOne
    private Seller seller;   // ✅ renamed from sellerId → seller

    @OneToMany(mappedBy = "order", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<OrderItem> orderItems = new ArrayList<>();

    @ManyToOne
    private Address shippingAddress;

    @Embedded
    private PaymentDetails paymentDetails = new PaymentDetails();

    private double totalMrpPrice;
    private Integer totalSellingPrice;
    private int totalItem;

    @Enumerated(EnumType.STRING)
    private OrderStatus orderStatus = OrderStatus.PENDING;

    @Enumerated(EnumType.STRING)
    private PaymentStatus paymentStatus = PaymentStatus.PENDING;

    private LocalDateTime orderDate;
    private LocalDateTime deliveryDate;

    @PrePersist
    public void prePersist() {
        this.orderDate = LocalDateTime.now();
        this.deliveryDate = LocalDateTime.now().plusDays(7);
    }
}
