package Controllers;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import service.UserServiceUser;
import model.User;
import java.io.IOException;

public class EnterCodeController {

    @FXML
    private TextField codeField; // Champ pour entrer le code

    @FXML
    private Label messageLabel; // Message d'erreur ou de succès

    private UserServiceUser userService = new UserServiceUser();
    private String email; // Email de l'utilisateur pour vérifier le code

    public void setEmail(String email) {
        this.email = email;
    }

    @FXML
    void verifyCode() {
        String codeStr = codeField.getText();

        if (codeStr.isEmpty()) {
            messageLabel.setText("Veuillez entrer le code.");
            return;
        }

        // Vérifier si le code est valide
        int enteredCode = Integer.parseInt(codeStr);
        User user = userService.getUserByEmail(email);

        if (user != null && userService.verifyCode(user.getId_user(), enteredCode)) {
            // Rediriger vers la page de réinitialisation du mot de passe
            try {
                FXMLLoader loader = new FXMLLoader(getClass().getResource("/ResetPassword.fxml"));
                Parent root = loader.load();

                ResetPasswordController resetPasswordController = loader.getController();
                resetPasswordController.setUser(user); // Passer l'utilisateur à la page suivante

                Stage stage = (Stage) codeField.getScene().getWindow();
                stage.setTitle("Réinitialisation du mot de passe");
                stage.setScene(new Scene(root));
                stage.show();
            } catch (IOException e) {
                e.printStackTrace();
            }
        } else {
            messageLabel.setText("Code incorrect. Réessayez.");
        }
    }
}
