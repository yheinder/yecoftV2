module com.yheinder.yecoft {

  // =========================================================================
  // 1. SYSTEM MODULES AND THIRD-PARTY LIBRARIES (DEPENDENCIES)
  // =========================================================================

  // Java Standard Libraries
  requires java.sql;
  requires java.naming;
  requires java.desktop;

  // JavaFX (Core UI and Graphics without FXML)
  requires javafx.controls;
  requires javafx.graphics;
  requires javafx.swing;

  // Hibernate & ORM
  requires org.hibernate.orm.core;
  requires jakarta.persistence; // Required if using standard JPA annotations

  // Utility Libraries
  requires static lombok;

  //third party
  requires swing.toast.notifications;
  requires com.miglayout.swing;
  requires com.github.weisj.jsvg;
  requires com.formdev.flatlaf.extras;
  requires com.formdev.flatlaf;
  requires com.github.librepdf.openpdf;
  requires swing.datetime.picker;
  requires com.opencsv;
  requires net.sf.jasperreports.core;
  requires net.sf.jasperreports.pdf;

  // =========================================================================
  // 2. REFLECTION ACCESS (OPEN PERMISSIONS)
  // =========================================================================

  // JavaFX Application Startup
  opens com.yheinder.yecoft to javafx.graphics;

  // Hibernate Persistence (Access to Entities, DTOs, and Records)
  opens com.yheinder.yecoft.model to org.hibernate.orm.core;
  opens com.yheinder.yecoft.dto to org.hibernate.orm.core;

  // =========================================================================
  // 3. PACKAGE EXPORTS (PUBLIC VISIBILITY)
  // =========================================================================

  // =========================================================================
  // ACCESS TO RESOURCES (Images, Reports, Topics, Sources)
  // =========================================================================
  opens fonts;
  opens icons;
  opens menuIcons;
  opens png;
  opens themes;

  // Main Package (Contains your App / Main JavaFX entry point)
  exports com.yheinder.yecoft;

  // Export app, dao, events, utils.ui, and view packages
  exports com.yheinder.yecoft.app;
  exports com.yheinder.yecoft.dao;
  exports com.yheinder.yecoft.event;
  exports com.yheinder.yecoft.event.events;
  exports com.yheinder.yecoft.util.ui;
  exports com.yheinder.yecoft.view.panels.settings;
  exports com.yheinder.yecoft.view.panels.products;
  exports com.yheinder.yecoft.view.panels.sellers;
  exports com.yheinder.yecoft.view.panels.quotation;
  exports com.yheinder.yecoft.view.panels.reports;
  exports com.yheinder.yecoft.view.panels.dashboard;
  exports com.yheinder.yecoft.view.panels.modals;
  exports com.yheinder.yecoft.view.components.table.renders;
  exports com.yheinder.yecoft.view.components.table.panel;
  exports com.yheinder.yecoft.view.components.table.models;
  exports com.yheinder.yecoft.view.components.raven.menu;

  // Export models, DTOs, controllers, and utility packages
  exports com.yheinder.yecoft.model;
  exports com.yheinder.yecoft.dto;
  exports com.yheinder.yecoft.controller;
  exports com.yheinder.yecoft.util;
  exports com.yheinder.yecoft.service;
  exports com.yheinder.yecoft.service.interfaces;
}