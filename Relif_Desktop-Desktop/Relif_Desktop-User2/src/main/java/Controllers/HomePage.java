package Controllers;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.stage.Stage;
import model.User;
import utils.SessionManager;

import java.io.IOException;

public class HomePage {

    @FXML
    private Label userLabel; // Label pour afficher le nom de l'utilisateur

    @FXML
    public void initialize() {
        // Récupérer l'utilisateur connecté depuis la session
        User loggedUser = (User) SessionManager.getInstance().getAttribute("user");

        if (loggedUser != null) {
            userLabel.setText("Bienvenue, " + loggedUser.getEmail_user());
            System.out.println("Utilisateur connecté : " + loggedUser.getEmail_user());
        } else {
            System.out.println("Aucun utilisateur connecté. Redirection vers la page de connexion.");
            redirigerVersLogin();
        }
    }

    private void redirigerVersLogin() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/Login.fxml"));
            Parent root = loader.load();
            Stage stage = new Stage();
            stage.setTitle("Connexion");
            stage.setScene(new Scene(root,1200,800));
            stage.show();

            // Fermer la fenêtre actuelle
            Stage currentStage = (Stage) userLabel.getScene().getWindow();
            currentStage.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void changerDeScene(ActionEvent event, String fichierFXML, String titreFenetre) throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource(fichierFXML));
        Parent root = loader.load();
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        stage.setTitle(titreFenetre);
        stage.setScene(new Scene(root));
        stage.show();
    }

    @FXML
    void ajouterUser(ActionEvent event) throws IOException {
        changerDeScene(event, "/AjouterUser.fxml", "Ajouter un utilisateur");
    }

    @FXML
    void afficherUser(ActionEvent event) throws IOException {
        changerDeScene(event, "/AfficherUser.fxml", "Afficher les utilisateurs");
    }

    @FXML
    void afficherUserProfil(ActionEvent event) throws IOException {
        changerDeScene(event, "/AfficherUserProfil.fxml", "Afficher les profils utilisateur");
    }

    @FXML
    void afficherAvis(ActionEvent event) throws IOException {
        changerDeScene(event, "/Avis.fxml", "Avis les utilisateurs");
    }
}
