package edu.icet.ecom.controller;

import com.jfoenix.controls.JFXComboBox;
import com.jfoenix.controls.JFXTextField;
import edu.icet.ecom.model.Customer;
import edu.icet.ecom.model.Order;
import edu.icet.ecom.model.Product;
import edu.icet.ecom.util.HibernateUtil;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import java.util.List;

public class OrdersController {

    @FXML
    private JFXComboBox<Customer> cmbCustomer;

    @FXML
    private JFXComboBox<Product> cmbProduct;

    @FXML
    private JFXTextField txtQuantity;

    @FXML
    private Label lblTotal;

    @FXML
    private TableView<Order> tblOrders;

    @FXML
    private TableColumn<Order, Integer> colOrderId;

    @FXML
    private TableColumn<Order, String> colCustomer, colProduct;

    @FXML
    private TableColumn<Order, Integer> colQuantity;

    @FXML
    private TableColumn<Order, Double> colTotal;

    private ObservableList<Order> orderList = FXCollections.observableArrayList();

    @FXML
    public void initialize() {
        // Setup table columns
        colOrderId.setCellValueFactory(new PropertyValueFactory<>("id"));
        colCustomer.setCellValueFactory(new PropertyValueFactory<>("customerName"));
        colProduct.setCellValueFactory(new PropertyValueFactory<>("productName"));
        colQuantity.setCellValueFactory(new PropertyValueFactory<>("quantity"));
        colTotal.setCellValueFactory(new PropertyValueFactory<>("total"));

        loadCustomers();
        loadProducts();
        loadOrders();
    }

    private void loadCustomers() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Query<Customer> query = session.createQuery("FROM Customer", Customer.class);
            cmbCustomer.setItems(FXCollections.observableArrayList(query.list()));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void loadProducts() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Query<Product> query = session.createQuery("FROM Product", Product.class);
            cmbProduct.setItems(FXCollections.observableArrayList(query.list()));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void loadOrders() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Query<Order> query = session.createQuery("FROM Order", Order.class);
            orderList.setAll(query.list());
            tblOrders.setItems(orderList);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @FXML
    private void handleAddOrder() {
        Customer selectedCustomer = cmbCustomer.getValue();
        Product selectedProduct = cmbProduct.getValue();
        if (selectedCustomer == null || selectedProduct == null || txtQuantity.getText().isEmpty()) {
            return;
        }

        int quantity = Integer.parseInt(txtQuantity.getText());
        double total = quantity * selectedProduct.getPrice();
        lblTotal.setText(String.valueOf(total));

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Transaction tx = session.beginTransaction();

            Order order = new Order();
            order.setCustomerName(selectedCustomer.getName());
            order.setProductName(selectedProduct.getName());
            order.setQuantity(quantity);
            order.setTotal(total);

            session.persist(order);
            tx.commit();

            loadOrders();
            clearFields();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @FXML
    private void handleClearFields() {
        clearFields();
    }

    private void clearFields() {
        cmbCustomer.getSelectionModel().clearSelection();
        cmbProduct.getSelectionModel().clearSelection();
        txtQuantity.clear();
        lblTotal.setText("0.00");
    }
}

