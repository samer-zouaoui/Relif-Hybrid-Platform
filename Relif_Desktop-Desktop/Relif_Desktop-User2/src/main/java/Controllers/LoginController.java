package Controllers;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import model.User;
import service.UserServiceUser;
import utils.SessionManager;

import java.io.IOException;

public class LoginController {

    @FXML private TextField emailField; // Champ pour l'email
    @FXML private PasswordField passwordField; // Champ pour le mot de passe
    @FXML private Label errorLabel; // Label pour afficher les messages d'erreur

    private UserServiceUser userService = new UserServiceUser();

    @FXML
    public void initialize() {
        // Vérifier si un utilisateur est déjà en session
        User loggedUser = (User) SessionManager.getInstance().getAttribute("user");
        if (loggedUser != null) {
            redirectToHome();
        }
    }

    @FXML
    void login() {
        String email = emailField.getText();
        String password = passwordField.getText();

        // Vérifier si les champs sont vides
        if (email.isEmpty() || password.isEmpty()) {
            errorLabel.setText("Veuillez remplir tous les champs.");
            return;
        }

        // Vérifier les informations de connexion
        User user = userService.login(email, password);

        if (user != null) {
            // Stocker l'utilisateur dans la session
            SessionManager.getInstance().setAttribute("user", user);
            SessionManager.getInstance().setUserId(user.getId_user()); // Stocker l'ID de l'utilisateur
            SessionManager.getInstance().setUserEmail(user.getEmail_user()); // Stocker l'e-mail de l'utilisateur
            System.out.println("Utilisateur connecté avec l'ID : " + user.getId_user());

            redirectToHome();
        } else {
            // Afficher un message d'erreur
            errorLabel.setText("Email ou mot de passe incorrect.");
        }
    }

    private void redirectToHome() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/HomePage.fxml"));
            Parent root = loader.load();

            // Récupérer la scène actuelle pour changer de fenêtre
            Stage stage = (Stage) emailField.getScene().getWindow();
            stage.setTitle("Accueil");
            stage.setScene(new Scene(root,1200,800));
            stage.show();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @FXML
    void redirectToInscription() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/AjouterUser.fxml"));
            Parent root = loader.load();

            Stage stage = (Stage) emailField.getScene().getWindow();
            stage.setTitle("Inscription");
            stage.setScene(new Scene(root));
            stage.show();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @FXML
    void redirectToForgotPassword() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/forgotpassword.fxml"));
            Parent root = loader.load();

            Stage stage = (Stage) emailField.getScene().getWindow();
            stage.setTitle("Mot de passe oublié");
            stage.setScene(new Scene(root));
            stage.show();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}