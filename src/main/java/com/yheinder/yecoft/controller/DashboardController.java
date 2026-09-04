package com.yheinder.yecoft.controller;

import com.yheinder.yecoft.service.interfaces.IDashboardService;
import com.yheinder.yecoft.view.panels.dashboard.Dashboard;

public class DashboardController {

    public DashboardController(IDashboardService dashboardService){
      this.dashboardService = dashboardService;
    }

    public Dashboard createDashboardPanel() {
        dashboardPanel = new Dashboard(this);
        return dashboardPanel;
    }

    public void refreshData() {
        var data = dashboardService.getDashboardData();
        if (data != null && dashboardPanel != null) {
            dashboardPanel.updateDashboard(data);
        }
    }

    private Dashboard dashboardPanel;
    private final IDashboardService dashboardService;
}
