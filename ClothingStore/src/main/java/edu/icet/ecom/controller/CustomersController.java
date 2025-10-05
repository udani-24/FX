package edu.icet.ecom.controller;

import com.jfoenix.controls.JFXTextField;
import edu.icet.ecom.model.Customer;
import edu.icet.ecom.util.HibernateUtil;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import java.util.List;

public class CustomersController {

    @FXML
    private JFXTextField txtName, txtEmail, txtPhone, txtAddress;

    @FXML
    private TableView<Customer> tblCustomers;

    @FXML
    private TableColumn<Customer, Integer> colId;

    @FXML
    private TableColumn<Customer, String> colName, colEmail, colPhone, colAddress;

    private ObservableList<Customer> customerList = FXCollections.observableArrayList();

    @FXML
    public void initialize() {
        colId.setCellValueFactory(new PropertyValueFactory<>("id"));
        colName.setCellValueFactory(new PropertyValueFactory<>("name"));
        colEmail.setCellValueFactory(new PropertyValueFactory<>("email"));
        colPhone.setCellValueFactory(new PropertyValueFactory<>("phone"));
        colAddress.setCellValueFactory(new PropertyValueFactory<>("address"));

        loadCustomers();
    }

    private void loadCustomers() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Query<Customer> query = session.createQuery("FROM Customer", Customer.class);
            List<Customer> list = query.list();
            customerList.setAll(list);
            tblCustomers.setItems(customerList);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @FXML
    private void handleAddCustomer() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Transaction tx = session.beginTransaction();

            Customer customer = new Customer();
            customer.setName(txtName.getText());
            customer.setEmail(txtEmail.getText());
            customer.setPhone(txtPhone.getText());
            customer.setAddress(txtAddress.getText());

            session.persist(customer);
            tx.commit();

            loadCustomers();
            clearFields();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @FXML
    private void handleUpdateCustomer() {
        Customer selected = tblCustomers.getSelectionModel().getSelectedItem();
        if (selected == null) return;

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Transaction tx = session.beginTransaction();

            selected.setName(txtName.getText());
            selected.setEmail(txtEmail.getText());
            selected.setPhone(txtPhone.getText());
            selected.setAddress(txtAddress.getText());

            session.merge(selected);
            tx.commit();

            loadCustomers();
            clearFields();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @FXML
    private void handleDeleteCustomer() {
        Customer selected = tblCustomers.getSelectionModel().getSelectedItem();
        if (selected == null) return;

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Transaction tx = session.beginTransaction();
            session.remove(selected);
            tx.commit();
            loadCustomers();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @FXML
    private void handleClearFields() {
        clearFields();
    }

    private void clearFields() {
        txtName.clear();
        txtEmail.clear();
        txtPhone.clear();
        txtAddress.clear();
    }
}
