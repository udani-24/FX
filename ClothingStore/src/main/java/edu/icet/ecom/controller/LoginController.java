package edu.icet.ecom.controller;

import com.jfoenix.controls.JFXPasswordField;
import com.jfoenix.controls.JFXTextField;
import edu.icet.ecom.model.User;
import edu.icet.ecom.util.HibernateUtil;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.stage.Stage;
import org.hibernate.Session;
import org.hibernate.query.Query;

public class LoginController {

    @FXML
    private JFXTextField txtEmail;

    @FXML
    private JFXPasswordField txtPassword;

    @FXML
    private Label lblStatus;

    @FXML
    private void handleLogin() {
        String email = txtEmail.getText();
        String password = txtPassword.getText();

        if (email.isEmpty() || password.isEmpty()) {
            lblStatus.setStyle("-fx-text-fill: orange;");
            lblStatus.setText("Please enter email and password");
            return;
        }

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Query<User> query = session.createQuery(
                    "FROM User WHERE email = :email AND password = :password", User.class);
            query.setParameter("email", email);
            query.setParameter("password", password);

            User user = query.uniqueResult();

            if (user != null) {
                lblStatus.setStyle("-fx-text-fill: green;");
                lblStatus.setText("Login Successful!");
                System.out.println("Welcome, " + user.getName());

                try {
                    FXMLLoader loader = new FXMLLoader(
                            getClass().getResource("/edu/icet/ecom/view/dashboard.fxml"));
                    Parent root = loader.load();

                    Stage stage = (Stage) txtEmail.getScene().getWindow();
                    stage.setScene(new Scene(root));
                    stage.setTitle("Clothify POS - Dashboard");
                    stage.centerOnScreen();
                    stage.show();

                } catch (Exception e) {
                    e.printStackTrace();
                }

            } else {
                lblStatus.setStyle("-fx-text-fill: red;");
                lblStatus.setText("Invalid email or password");
            }
        } catch (Exception e) {
            lblStatus.setStyle("-fx-text-fill: red;");
            lblStatus.setText("Database error occurred");
            e.printStackTrace();
        }
    }
}
