package com.mobileCafe.service.impl;

import com.mobileCafe.model.Seller;
import com.mobileCafe.model.SellerReport;
import com.mobileCafe.repository.SellerReportRepository;
import com.mobileCafe.service.SellerReportService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class SellerReportServiceImpl implements SellerReportService {

    private final SellerReportRepository sellerReportRepository;

    @Override
    public SellerReport getSellerReport(Seller seller) {


     SellerReport sr=sellerReportRepository.findBySellerId(seller.getId());
      if(sr==null){
          SellerReport newReport=new SellerReport();
          newReport.setSeller(seller);
          return sellerReportRepository.save(newReport);
      }
      return sr;
    }

    @Override
    public SellerReport updateSellerReport(SellerReport sellerReport) {
        return sellerReportRepository.save(sellerReport);
    }
}
