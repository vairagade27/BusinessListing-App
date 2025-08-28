package com.webmagnet.BusinessListing.model;

import com.webmagnet.BusinessListing.domain.PaymentStatus;
import jakarta.persistence.Embeddable;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import lombok.*;

@Embeddable
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PaymentDetails {

    private String paymentId;

    private String razorpayPaymentLinkedId;

    private String razorpayPaymentLinkReference;

    private String razorpayPaymentLinkStatus;

    private String razorpayPaymentId;

    @Enumerated(EnumType.STRING)
    private PaymentStatus status = PaymentStatus.PENDING;
}
