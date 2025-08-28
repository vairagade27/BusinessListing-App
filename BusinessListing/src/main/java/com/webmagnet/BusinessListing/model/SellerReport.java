package com.webmagnet.BusinessListing.model;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@EqualsAndHashCode
public class SellerReport {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne(optional = false)
    @JoinColumn(name = "seller_id", nullable = false, unique = true)
    private Seller seller;

    // Financial metrics (use BigDecimal for currency safety)
    private BigDecimal totalEarnings = BigDecimal.ZERO;
    private BigDecimal totalSales = BigDecimal.ZERO;
    private BigDecimal totalRefunds = BigDecimal.ZERO;
    private BigDecimal totalTax = BigDecimal.ZERO;
    private BigDecimal netEarnings = BigDecimal.ZERO;

    // Performance metrics
    private Integer totalOrders = 0;
    private Integer canceledOrders = 0;
    private Integer totalTransactions = 0;

    @PrePersist
    public void prePersist() {
        if (totalEarnings == null) totalEarnings = BigDecimal.ZERO;
        if (totalSales == null) totalSales = BigDecimal.ZERO;
        if (totalRefunds == null) totalRefunds = BigDecimal.ZERO;
        if (totalTax == null) totalTax = BigDecimal.ZERO;
        if (netEarnings == null) netEarnings = BigDecimal.ZERO;

        if (totalOrders == null) totalOrders = 0;
        if (canceledOrders == null) canceledOrders = 0;
        if (totalTransactions == null) totalTransactions = 0;
    }
}
