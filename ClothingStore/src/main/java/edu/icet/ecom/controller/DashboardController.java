package edu.icet.ecom.controller;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.layout.AnchorPane;
import java.io.IOException;

public class DashboardController {

    @FXML
    private AnchorPane contentArea;

    @FXML
    private void openProducts() {
        loadUI("/edu/icet/ecom/view/products.fxml");
    }

    @FXML
    private void openCustomers() {
        loadUI("/edu/icet/ecom/view/customers.fxml");
    }

    @FXML
    private void openOrders() {
        loadUI("/edu/icet/ecom/view/orders.fxml");
    }

    @FXML
    private void openReports() {
        loadUI("/edu/icet/ecom/view/reports.fxml");
    }

    @FXML
    private void handleLogout() {
        System.out.println("Logging out...");
        // Later we’ll load login.fxml back here.
    }

    private void loadUI(String fxmlPath) {
        try {
            Parent fxml = FXMLLoader.load(getClass().getResource(fxmlPath));
            contentArea.getChildren().setAll(fxml);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
