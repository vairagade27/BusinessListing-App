package com.webmagnet.BusinessListing.model;

import jakarta.persistence.Embeddable;
import lombok.*;

@Embeddable
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class BankDetails {
    private String accountHolderName;
    private String accountNumber;
    private String ifscCode;
//    private String bankName;
}