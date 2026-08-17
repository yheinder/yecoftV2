package com.yheinder.yecoft.service;

import com.yheinder.yecoft.dao.ReportsDAO;
import com.yheinder.yecoft.dto.QuoteProductDTO;
import com.yheinder.yecoft.event.events.QuotePDFEvent;
import com.yheinder.yecoft.dto.QuoteReportDTO;
import com.yheinder.yecoft.dto.ReportsDTO;
import com.yheinder.yecoft.event.events.QuoteReviewEvent;
import com.yheinder.yecoft.util.HibernateConnection;
import org.hibernate.Session;
import java.util.List;
import java.util.Optional;

public class ReportsService {

  public List<ReportsDTO> getReports(){
    Session session = null;

    try{
      session = HibernateConnection.getSessionFactory().openSession();

      ReportsDAO reportDAO = new ReportsDAO();
      return reportDAO.getReports(session);

    } catch (Exception e) {
      throw new RuntimeException(e);
    }finally {
      if (session != null && session.isOpen()) session.close();
    }
  }

  public String getReportName(QuotePDFEvent id){
    Session session = null;

    try{
      session = HibernateConnection.getSessionFactory().openSession();

      ReportsDAO reportsDAO = new ReportsDAO();
      return reportsDAO.getReportName(session,id);
    } catch (Exception e) {
      throw new RuntimeException(e);
    }finally {
      if (session != null && session.isOpen()) session.close();
    }
  }

  public Optional<QuoteReportDTO> getReportView(QuoteReviewEvent id){
    Session session = null;

    try{
      session = HibernateConnection.getSessionFactory().openSession();

      ReportsDAO reportsDAO = new ReportsDAO();

      Optional<QuoteReportDTO> header =  reportsDAO.getReportHeader(session,id.idQuote());

      if (header.isEmpty()) return Optional.empty();

      List<QuoteProductDTO> products = reportsDAO.getQuoteProducts(session, id.idQuote());

      QuoteReportDTO h = header.get();

      // Reconstruimos el record asignando la lista de productos
      QuoteReportDTO fullReport = new QuoteReportDTO(
        h.idQuotation(),
        h.quotationName(),
        h.client(),
        h.gender(),
        h.sellerName(),
        h.totalPrice(),
        h.date(),
        h.sold(),
        h.payMethod(),
        h.reference(),
        h.soldDate(),
        products
      );

      return Optional.of(fullReport);

    }catch (Exception e){
      throw new RuntimeException();
    }finally {
      if(session != null && session.isOpen()) session.close();
    }

  }
}
