package com.webmagnet.BusinessListing.controller;

import com.webmagnet.BusinessListing.domain.AccountStatus;
import com.webmagnet.BusinessListing.exceptions.SellerException;
import com.webmagnet.BusinessListing.model.Seller;
import com.webmagnet.BusinessListing.service.SellerService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api")
public class AdminController {
    private final SellerService sellerService;

    @PatchMapping("/seller/{id}/status/{status}")
    public ResponseEntity<Seller> updateSellerStatus(@PathVariable Long id,
                                                     @PathVariable AccountStatus status) throws Exception {
        Seller updatedSeller=sellerService.updateSellerAccountStatus(id, status);
        return ResponseEntity.ok(updatedSeller);
    }
}
