package com.yheinder.yecoft.controller;

import com.yheinder.yecoft.event.EventBus;
import com.yheinder.yecoft.event.events.CreateSellerRequestEvent;
import com.yheinder.yecoft.event.events.NotificationSentEvent;
import com.yheinder.yecoft.event.events.SellerCreatedEvent;
import com.yheinder.yecoft.service.interfaces.ISellerService;
import com.yheinder.yecoft.util.ui.ModalManager;
import com.yheinder.yecoft.view.panels.modals.CreateSeller;
import com.yheinder.yecoft.view.panels.sellers.Seller;
import raven.toast.Notifications;

public class SellerController {

  public SellerController(ISellerService sellerService) {
    this.sellerService = sellerService;

    EventBus.subscribe(CreateSellerRequestEvent.class, this::openCreateSellerModal);
    EventBus.subscribe(SellerCreatedEvent.class, this::saveSeller);
  }

  public Seller createSellersPanel(){
    sellersPanel = new Seller();
    loadData();
    return sellersPanel;
  }

  private void loadData() {
    sellersPanel.setSellerData(sellerService.getSellersReport());
  }

  private void openCreateSellerModal(CreateSellerRequestEvent cs){
    CreateSeller csp = new CreateSeller();
    ModalManager.showModal(sellersPanel, "Crear Nuevo Vendedor", csp);
  }

  private void saveSeller(SellerCreatedEvent sc){
    sellerService.saveNewSeller(sc.newSeller());
    EventBus.publish(new NotificationSentEvent("Vendedor Agregado exitosamente", Notifications.Type.SUCCESS));
    loadData();
  }

  //--VARIABLES--//
  private Seller sellersPanel;
  private final ISellerService sellerService;
}
