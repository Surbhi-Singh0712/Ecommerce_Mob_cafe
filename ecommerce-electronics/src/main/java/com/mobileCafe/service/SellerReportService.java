package com.mobileCafe.service;

import com.mobileCafe.model.Seller;
import com.mobileCafe.model.SellerReport;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SellerReportService  {
    SellerReport getSellerReport(Seller seller);
    SellerReport updateSellerReport(SellerReport sellerReport);
}
