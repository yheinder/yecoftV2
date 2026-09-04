package com.yheinder.yecoft.service.interfaces;
import com.yheinder.yecoft.dto.NewSellerDTO;
import com.yheinder.yecoft.dto.SellerDTO;
import com.yheinder.yecoft.dto.SellerReportDTO;
import com.yheinder.yecoft.model.Seller;
import org.hibernate.Session;

import java.util.List;

public interface ISellerService {
  List<SellerDTO> getSellersArray();
  List<SellerReportDTO> getSellersReport();
  Seller getSeller(Session session, String name);
  void saveNewSeller(NewSellerDTO newSeller);
}
