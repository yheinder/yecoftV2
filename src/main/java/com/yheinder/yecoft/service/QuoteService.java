package com.yheinder.yecoft.service;

import com.yheinder.yecoft.dao.CounterDAO;
import com.yheinder.yecoft.dao.LineDAO;
import com.yheinder.yecoft.dao.QuoteDAO;
import com.yheinder.yecoft.dto.CounterDTO;
import com.yheinder.yecoft.dto.LineProductDTO;
import com.yheinder.yecoft.dto.QuoteDataAndLinesDTO;
import com.yheinder.yecoft.model.Product;
import com.yheinder.yecoft.model.Quotation;
import com.yheinder.yecoft.model.QuoteCounters;
import com.yheinder.yecoft.model.QuoteProduct;
import com.yheinder.yecoft.model.QuoteProductId;
import com.yheinder.yecoft.model.Sale;
import com.yheinder.yecoft.model.Seller;
import com.yheinder.yecoft.service.interfaces.IQuoteService;
import com.yheinder.yecoft.util.HibernateConnection;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.time.LocalDate;

public class QuoteService implements IQuoteService {

  public CounterDTO getQuoteCounts(){
    CounterDTO counter;
    Transaction transaction= null;
    Session session = null;

    try{
      session = HibernateConnection.getSessionFactory().openSession();
      transaction = session.beginTransaction();
      int currentYear = LocalDate.now().getYear();

      QuoteCounters counts = counterDAO.getQuoteCounts(session, currentYear);

      if (counts != null){
        counter = new CounterDTO(counts.getYear(),counts.getCounter());
      }else{
        counter = new CounterDTO(currentYear,0);
      }

      transaction.commit();
    } catch (Exception e) {
      if (transaction != null && transaction.isActive()) transaction.rollback();
      throw e;
    }finally {
      if (session != null && session.isOpen()) session.close();
    }
    return counter;
  }

  public void createQuote(QuoteDataAndLinesDTO qdl){
    Transaction transaction = null;
    Session session = null;

    try {
      session = HibernateConnection.getSessionFactory().openSession();
      transaction = session.beginTransaction();

      var data = qdl.data();
      var lines = qdl.lines();

      SellerService sellerService = new SellerService();
      ProductService productService = new ProductService();
      QuoteDAO quoteDAO = new QuoteDAO();
      LineDAO lDAO = new LineDAO();

      Seller seller = sellerService.getSeller(session, data.seller());

      Quotation quote = new Quotation();
      quote.setQuotationName(data.name());
      quote.setClient(data.client());
      quote.setGender(data.gender());
      quote.setSeller(seller);
      quote.setTotalPrice(data.totalPrice());
      quote.setDate(data.date());
      quote.setSold(data.sold());

      quoteDAO.saveQuote(session, quote);

      int currentYear = LocalDate.now().getYear();
      CounterDAO counter = new CounterDAO();
      counter.addOrUpdateCount(session,currentYear);

      int idQ = quote.getIdQuotation();

      if (data.sold()){
        Sale sale = new Sale();
        sale.setQuotation(quote);
        sale.setPaymentMethod(data.payMethod());
        sale.setDate(data.date());
        sale.setReference(data.reference());
        quoteDAO.saveSale(session, sale);
      }

      int batchSize = 30;

      for (int i = 0; i < lines.size(); i++){
        LineProductDTO line = lines.get(i);

        Product p = productService.getProduct(session, line.getIdProduct());
        productService.updateStock(session, p, line.getQuantity(), data.sold());

        var quoteProductId = new QuoteProductId(p.getIdProduct(), idQ);
        var quoteProduct = new QuoteProduct();
        quoteProduct.setId(quoteProductId);
        quoteProduct.setQuotation(quote);
        quoteProduct.setProduct(p);
        quoteProduct.setQuantity(line.getQuantity());
        quoteProduct.setSpecialPrice(line.getPrice());

        lDAO.saveLine(session, quoteProduct);

        if (i > 0 && i % batchSize == 0){
          session.flush();
          session.clear();
        }
      }

      transaction.commit();
    } catch (Exception e){
      if (transaction != null && transaction.isActive()){
        try {
          transaction.rollback();
        } catch (Exception ex) {
          // Manejo opcional de error en rollback
        }
      }
      throw new RuntimeException("Error al crear la cotización: " + e.getMessage(), e);
    } finally {
      if (session != null && session.isOpen()){
        session.close();
      }
    }
  }

  //---VARIABLES---//
  private final CounterDAO counterDAO = new CounterDAO();
}
