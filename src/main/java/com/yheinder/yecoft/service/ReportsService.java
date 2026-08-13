package com.yheinder.yecoft.service;

import com.yheinder.yecoft.dao.ReportsDAO;
import com.yheinder.yecoft.dto.PDF_DTO;
import com.yheinder.yecoft.dto.ReportsDTO;
import com.yheinder.yecoft.util.HibernateConnection;
import org.hibernate.Session;
import java.util.List;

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

  public String getReportName(PDF_DTO id){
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
}
