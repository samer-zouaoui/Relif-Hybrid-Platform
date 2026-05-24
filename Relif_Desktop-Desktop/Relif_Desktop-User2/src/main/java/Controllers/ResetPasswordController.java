package Controllers;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.stage.Stage;
import service.UserServiceUser;
import model.User;

public class ResetPasswordController {

    @FXML
    private PasswordField newPasswordField;

    @FXML
    private PasswordField confirmPasswordField;

    @FXML
    private Label messageLabel;

    private UserServiceUser userService = new UserServiceUser();
    private User user; // L'utilisateur en cours

    public void setUser(User user) {
        this.user = user;
    }

    @FXML
    void resetPassword() {
        String newPassword = newPasswordField.getText();
        String confirmPassword = confirmPasswordField.getText();

        if (newPassword.isEmpty() || confirmPassword.isEmpty()) {
            messageLabel.setText("Veuillez remplir tous les champs.");
            return;
        }

        if (!newPassword.equals(confirmPassword)) {
            messageLabel.setText("Les mots de passe ne correspondent pas.");
            return;
        }

        // Mettre à jour le mot de passe
        userService.updatePassword(user.getId_user(), newPassword);
        messageLabel.setText("Mot de passe mis à jour avec succès.");

        // Fermer la fenêtre après la mise à jour
        Stage stage = (Stage) newPasswordField.getScene().getWindow();
        stage.close();
    }


}
