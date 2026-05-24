package Controllers;


import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.TextField;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.stage.Stage;
import service.UserServiceUser;

import java.io.IOException;
import java.util.Date;
import java.util.regex.Pattern;

public class AjouterUser {

    @FXML
    private TextField nom;

    @FXML
    private TextField prenom;

    @FXML
    private TextField age;

    @FXML
    private TextField Adresse;

    @FXML
    private TextField Email;

    @FXML
    private TextField NUM;

    @FXML
    private TextField pw;

    private final UserServiceUser userService = new UserServiceUser();

    @FXML
    private void save(ActionEvent event) {
        // Vérifier si les champs sont remplis
        if (nom.getText().isEmpty() || prenom.getText().isEmpty() || age.getText().isEmpty()
                || Adresse.getText().isEmpty() || Email.getText().isEmpty() || NUM.getText().isEmpty()
                || pw.getText().isEmpty()) {
            showError("Veuillez remplir tous les champs !");
            return;
        }

        // Vérification du format de l'email
        if (!isValidEmail(Email.getText())) {
            showError("Email invalide. Veuillez entrer un email valide.");
            return;
        }

        // Vérification que nom et prénom ne contiennent pas de chiffres
        if (!isValidName(nom.getText()) || !isValidName(prenom.getText())) {
            showError("Le nom et le prénom ne doivent pas contenir de chiffres.");
            return;
        }

        // Vérification de l'âge (doit être un nombre entier positif)
        int userAge;
        try {
            userAge = Integer.parseInt(age.getText());
            if (userAge <= 0) {
                showError("L'âge doit être un entier positif.");
                return;
            }
        } catch (NumberFormatException e) {
            showError("L'âge doit être un nombre valide.");
            return;
        }

        // Vérification que le mot de passe n'est pas vide
        if (pw.getText().length() < 6) {
            showError("Le mot de passe doit contenir au moins 6 caractères.");
            return;
        }

        // Création d'un nouvel utilisateur
        model.User user = new model.User();
        user.setNom_user(nom.getText());
        user.setPrenom_user(prenom.getText());
        user.setEmail_user(Email.getText());
        user.setNum_user(NUM.getText());
        user.setAdresse_user(Adresse.getText());
        user.setAge_user(userAge);
        user.setPoint_user(0); // Valeur par défaut
        user.setPw_user(pw.getText());
        user.setDate_inscri(new Date()); // Date d'inscription actuelle

        // Enregistrer l'utilisateur dans la base de données
        userService.add(user);
        showSuccess("Utilisateur ajouté avec succès !");
        clearFields();
    }

    // Méthode pour vérifier si une adresse email est valide
    private boolean isValidEmail(String email) {
        String emailRegex = "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$";
        return Pattern.matches(emailRegex, email);
    }

    // Méthode pour vérifier si un nom ou prénom contient uniquement des lettres
    private boolean isValidName(String name) {
        return name.matches("^[a-zA-Z]+$");
    }

    private void showError(String message) {
        Alert alert = new Alert(AlertType.ERROR);
        alert.setTitle("Erreur");
        alert.setHeaderText("Erreur");
        alert.setContentText(message);
        alert.showAndWait();
    }

    private void showSuccess(String message) {
        Alert alert = new Alert(AlertType.INFORMATION);
        alert.setTitle("Succès");
        alert.setHeaderText("Succès");
        alert.setContentText(message);
        alert.showAndWait();
    }

    // Méthode pour vider les champs après un enregistrement réussi
    private void clearFields() {
        nom.clear();
        prenom.clear();
        age.clear();
        Adresse.clear();
        Email.clear();
        NUM.clear();
        pw.clear();
    }


    @FXML
    private void Afficher(ActionEvent event) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/login.fxml"));
            Parent root = loader.load();

            // Ouvrir une nouvelle fenêtre avec la liste des utilisateurs
            Stage stage = new Stage();
            stage.setTitle("Liste des Utilisateurs");
            stage.setScene(new Scene(root));
            stage.show();
        } catch (IOException e) {
            System.err.println("Erreur lors du chargement de la fenêtre : " + e.getMessage());
        }
    }

}
