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
import javax.mail.*;
import javax.mail.internet.*;
import java.io.IOException;
import java.util.Properties;

public class ForgotPasswordController {

    @FXML
    private TextField emailField; // Champ pour l'email

    @FXML
    private Label messageLabel; // Label pour afficher les messages

    private UserServiceUser userService = new UserServiceUser();

    @FXML
    void sendResetLink() {
        String email = emailField.getText();

        if (email.isEmpty()) {
            messageLabel.setText("Veuillez entrer votre adresse e-mail.");
            return;
        }

        User user = userService.getUserByEmail(email);

        if (user != null) {
            int verificationCode = generateVerificationCode();
            userService.storeVerificationCode(user.getId_user(), verificationCode);

            sendEmail(user.getEmail_user(), "Code de vérification",
                    "Votre code de vérification est : " + verificationCode);

            // Rediriger vers la page de vérification du code
            try {
                FXMLLoader loader = new FXMLLoader(getClass().getResource("/EnterCode.fxml"));
                Parent root = loader.load();

                // Passer l'email à la page suivante
                EnterCodeController enterCodeController = loader.getController();
                enterCodeController.setEmail(user.getEmail_user());

                Stage stage = (Stage) emailField.getScene().getWindow();
                stage.setTitle("Vérification du code");
                stage.setScene(new Scene(root));
                stage.show();
            } catch (IOException e) {
                e.printStackTrace();
            }
        } else {
            messageLabel.setText("Aucun utilisateur trouvé avec cette adresse e-mail.");
        }
    }
    private int generateVerificationCode() {
        return (int) (Math.random() * 900000) + 100000; // Code à 6 chiffres
    }



    private void sendEmail(String to, String subject, String body) {
        final String username = "samer.zouaoui@esprit.tn"; // Remplacez par votre adresse e-mail
        final String password = "kzwy oixs fhqo hwhg"; // Remplacez par votre mot de passe

        Properties props = new Properties();
        props.put("mail.smtp.auth", "true");
        props.put("mail.smtp.starttls.enable", "true");
        props.put("mail.smtp.host", "smtp.gmail.com");
        props.put("mail.smtp.port", "587");

        Session session = Session.getInstance(props,
                new javax.mail.Authenticator() {
                    protected PasswordAuthentication getPasswordAuthentication() {
                        return new PasswordAuthentication(username, password);
                    }
                });

        try {
            Message message = new MimeMessage(session);
            message.setFrom(new InternetAddress(username));
            message.setRecipients(Message.RecipientType.TO, InternetAddress.parse(to));
            message.setSubject(subject);
            message.setText(body);

            Transport.send(message);

            System.out.println("E-mail envoyé avec succès à : " + to);
        } catch (MessagingException e) {
            e.printStackTrace();
            messageLabel.setText("Erreur lors de l'envoi de l'e-mail. Veuillez réessayer.");
        }
    }

}