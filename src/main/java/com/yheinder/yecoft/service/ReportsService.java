package com.yheinder.yecoft.service;

import com.yheinder.yecoft.dao.QuoteDAO;
import com.yheinder.yecoft.dao.ReportsDAO;
import com.yheinder.yecoft.dao.SaleDAO;
import com.yheinder.yecoft.dto.NewSaleDTO;
import com.yheinder.yecoft.dto.QuoteProductDTO;
import com.yheinder.yecoft.event.events.QuotePDFEvent;
import com.yheinder.yecoft.dto.QuoteReportDTO;
import com.yheinder.yecoft.dto.ReportsDTO;
import com.yheinder.yecoft.event.events.QuoteReviewEvent;
import com.yheinder.yecoft.model.Product;
import com.yheinder.yecoft.model.Quotation;
import com.yheinder.yecoft.model.QuoteProduct;
import com.yheinder.yecoft.model.Sale;
import com.yheinder.yecoft.service.interfaces.IReportsService;
import com.yheinder.yecoft.util.HibernateConnection;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Optional;

public class ReportsService implements IReportsService {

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

  public boolean convertQuotation(NewSaleDTO NewSale){
    Session session = null;
    Transaction transaction = null;

    try {
      session = HibernateConnection.getSessionFactory().openSession();
      transaction = session.beginTransaction();

      QuoteDAO quoteDAO = new QuoteDAO();
      SaleDAO saleDAO = new SaleDAO();


      // 1. Obtener la cotización
      Quotation quotation = quoteDAO.getQuoteById(session, NewSale.idQuote());
      if (quotation == null) {
        throw new IllegalArgumentException("La cotización ID " + NewSale.idQuote() + " no fue encontrada.");
      }

      // 2. Cambiar estado de la cotización y actualizar vía DAO
      quotation.setSold(true);
      System.out.println(quotation.getQuoteProducts());

      // 3. Mapear y crear la Venta (Sale)
      Sale newSale = new Sale();
      newSale.setQuotation(quotation);
      newSale.setPaymentMethod(NewSale.payMethod());
      newSale.setReference(NewSale.reference());
      newSale.setDate(LocalDate.now().format(DateTimeFormatter.ISO_LOCAL_DATE));
      quotation.setSale(newSale);

      // 4. Actualizar Products
      for (QuoteProduct qp : quotation.getQuoteProducts()){
        Product product = qp.getProduct();

        int newReserve = product.getReservedQuantity() - qp.getQuantity();
        int newQuantity = product.getQuantity() - qp.getQuantity();

        product.setReservedQuantity(newReserve);
        product.setQuantity(newQuantity);
      }


      // 5. Persistir la venta vía DAO
      quoteDAO.updateQuote(session, quotation);
      saleDAO.saveSale(session, newSale);

      // 6. Confirmar transacción
      transaction.commit();
      return true;

    } catch (Exception e) {
      if (transaction != null && transaction.isActive()) {
        transaction.rollback();
      }
      System.err.println(e.getMessage());
      throw new RuntimeException("Error al convertir la cotización a venta: " + e.getMessage(), e);

    } finally {
      if (session != null && session.isOpen()) {
        session.close();
      }
    }
  }

  public boolean isReportSold(int id) {
    Session session = null;
    try{
      session = HibernateConnection.getSessionFactory().openSession();
      QuoteDAO qDAO= new QuoteDAO();
      return qDAO.isQuoteSold(session, id);
    }catch (Exception e){
      System.err.println("problema al encontrar quote" + e.getMessage());
    }finally {
      if (session != null && session.isOpen()) session.close();
    }
    return false;
  }
}
