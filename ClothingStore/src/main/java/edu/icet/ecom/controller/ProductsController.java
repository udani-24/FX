package edu.icet.ecom.controller;

import com.jfoenix.controls.JFXTextField;
import edu.icet.ecom.model.Product;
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

public class ProductsController {

    @FXML
    private JFXTextField txtCategory, txtName, txtPrice, txtQuantity, txtSupplier;

    @FXML
    private TableView<Product> tblProducts;

    @FXML
    private TableColumn<Product, Integer> colId;

    @FXML
    private TableColumn<Product, String> colCategory, colName, colSupplier;

    @FXML
    private TableColumn<Product, Double> colPrice;

    @FXML
    private TableColumn<Product, Integer> colQuantity;

    private ObservableList<Product> productList = FXCollections.observableArrayList();

    @FXML
    public void initialize() {
        colId.setCellValueFactory(new PropertyValueFactory<>("id"));
        colCategory.setCellValueFactory(new PropertyValueFactory<>("category"));
        colName.setCellValueFactory(new PropertyValueFactory<>("name"));
        colPrice.setCellValueFactory(new PropertyValueFactory<>("price"));
        colQuantity.setCellValueFactory(new PropertyValueFactory<>("quantity"));
        colSupplier.setCellValueFactory(new PropertyValueFactory<>("supplier"));

        loadProducts();
    }

    private void loadProducts() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Query<Product> query = session.createQuery("FROM Product", Product.class);
            List<Product> list = query.list();
            productList.setAll(list);
            tblProducts.setItems(productList);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @FXML
    private void handleAddProduct() {

        if (txtCategory.getText().isEmpty() || txtName.getText().isEmpty()
                || txtPrice.getText().isEmpty() || txtQuantity.getText().isEmpty()
                || txtSupplier.getText().isEmpty()) {
            System.out.println("Please fill all fields before adding a product.");
            return;
        }

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Transaction tx = session.beginTransaction();

            Product product = new Product();
            product.setCategory(txtCategory.getText());
            product.setName(txtName.getText());
            product.setPrice(Double.parseDouble(txtPrice.getText()));
            product.setQuantity(Integer.parseInt(txtQuantity.getText()));
            product.setSupplier(txtSupplier.getText());

            session.persist(product);
            tx.commit();

            loadProducts();
            clearFields();
            System.out.println("Product added successfully.");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @FXML
    private void handleUpdateProduct() {
        Product selected = tblProducts.getSelectionModel().getSelectedItem();
        if (selected == null) {
            System.out.println("Please select a product to update.");
            return;
        }


        if (txtCategory.getText().isEmpty() || txtName.getText().isEmpty()
                || txtPrice.getText().isEmpty() || txtQuantity.getText().isEmpty()
                || txtSupplier.getText().isEmpty()) {
            System.out.println("Please fill all fields before updating a product.");
            return;
        }

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Transaction tx = session.beginTransaction();

            selected.setCategory(txtCategory.getText());
            selected.setName(txtName.getText());
            selected.setPrice(Double.parseDouble(txtPrice.getText()));
            selected.setQuantity(Integer.parseInt(txtQuantity.getText()));
            selected.setSupplier(txtSupplier.getText());

            session.merge(selected);
            tx.commit();

            loadProducts();
            clearFields();
            System.out.println("Product updated successfully.");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }



    @FXML
    private void handleDeleteProduct() {
        Product selected = tblProducts.getSelectionModel().getSelectedItem();
        if (selected == null) return;

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Transaction tx = session.beginTransaction();
            session.remove(selected);
            tx.commit();
            loadProducts();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @FXML
    private void handleClearFields() {
        clearFields();
    }

    private void clearFields() {
        txtCategory.clear();
        txtName.clear();
        txtPrice.clear();
        txtQuantity.clear();
        txtSupplier.clear();
    }
}
