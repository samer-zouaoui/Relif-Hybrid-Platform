package Controllers;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.chart.BarChart;
import javafx.scene.chart.XYChart;
import javafx.scene.control.*;
import model.Avis;
import service.AvisService_User;
import utils.SessionManager;
import javafx.scene.control.Alert;

import java.io.IOException;
import javax.mail.*;
import javax.mail.internet.InternetAddress;
import javax.mail.internet.MimeMessage;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Properties;

import com.itextpdf.text.Document;
import com.itextpdf.text.DocumentException;
import com.itextpdf.text.Paragraph;
import com.itextpdf.text.pdf.PdfWriter;

import java.io.FileOutputStream;

public class AvisController {
    @FXML
    private TextField idAvisField;

    @FXML
    private TextField commentaireField;
    @FXML
    private TextField commentaireField1;
    @FXML
    private ChoiceBox<Integer> noteChoiceBox;
    @FXML
    private TableView<Avis> tableAvis;
    @FXML
    private TableColumn<Avis, Integer> colUtilisateurId;
    @FXML
    private TableColumn<Avis, Integer> colEventId;
    @FXML
    private TableColumn<Avis, Integer> colNote;
    @FXML
    private TableColumn<Avis, String> colCommentaire;
    @FXML
    private TableColumn<Avis, String> colDate;
    @FXML
    private BarChart<String, Number> noteChart;

    private AvisService_User avisServiceUser = new AvisService_User();
    private ObservableList<Avis> avisList = FXCollections.observableArrayList();

    @FXML
    public void initialize() {
        // Initialiser le ChoiceBox avec les notes de 1 à 5
        noteChoiceBox.setItems(FXCollections.observableArrayList(1, 2, 3, 4, 5));

        // Afficher les avis existants
        afficherAvis();

        // Configurer le graphique des notes
        configurerGraphiqueNotes();
    }

    @FXML
    public void ajouterAvis() {
        // Vérifier si tous les champs sont remplis
        if (noteChoiceBox.getValue() == null || commentaireField.getText().isEmpty()) {
            Alert alert = new Alert(Alert.AlertType.ERROR, "Veuillez remplir tous les champs !");
            alert.show();
            return;
        }

        // Récupérer l'utilisateur connecté depuis la session
        SessionManager sessionManager = SessionManager.getInstance();
        Integer userId = sessionManager.getUserId(); // Récupérer l'ID de l'utilisateur
        String userEmail = sessionManager.getUserEmail(); // Récupérer l'e-mail de l'utilisateur

        // Vérifier si l'utilisateur est connecté
        if (userId == null || userEmail == null) {
            System.out.println("Erreur : Utilisateur non connecté ou informations manquantes.");
            Alert alert = new Alert(Alert.AlertType.ERROR, "Veuillez vous connecter pour ajouter un avis !");
            alert.show();
            return;
        } else {
            System.out.println("Utilisateur connecté : ID = " + userId + ", Email = " + userEmail);
        }

        // Créer un nouvel avis
        Avis avis = new Avis(userId, 1, noteChoiceBox.getValue(), commentaireField.getText());

        // Ajouter l'avis
        avisServiceUser.ajouterAvis(avis);

        // Envoyer un e-mail de remerciement
        sendEmail(userEmail, "Merci pour votre avis", "Nous vous remercions pour votre avis. Votre note : " + avis.getNote());

        // Rafraîchir la liste des avis
        afficherAvis();

        // Mettre à jour le graphique
        configurerGraphiqueNotes();

        // Réinitialiser les champs
        commentaireField.clear();
        noteChoiceBox.setValue(null);
    }

    public void afficherAvis() {
        // Récupérer la liste des avis depuis le service
        List<Avis> list = avisServiceUser.getAvis();

        // Mettre à jour la TableView
        avisList.clear();
        avisList.addAll(list);
        tableAvis.setItems(avisList);

        // Lier les colonnes aux propriétés de l'objet Avis
        colUtilisateurId.setCellValueFactory(cellData -> cellData.getValue().utilisateurIdProperty().asObject());
        colEventId.setCellValueFactory(cellData -> cellData.getValue().idEventProperty().asObject());
        colNote.setCellValueFactory(cellData -> cellData.getValue().noteProperty().asObject());
        colCommentaire.setCellValueFactory(cellData -> cellData.getValue().commentaireProperty());
        colDate.setCellValueFactory(cellData -> cellData.getValue().dateCreationProperty().asString());
    }

    private void configurerGraphiqueNotes() {
        // Récupérer les avis
        List<Avis> avisList = avisServiceUser.getAvis();

        // Compter le nombre d'avis par note
        Map<Integer, Integer> noteCounts = new HashMap<>();
        for (Avis avis : avisList) {
            int note = avis.getNote();
            noteCounts.put(note, noteCounts.getOrDefault(note, 0) + 1);
        }

        // Créer une série de données pour le graphique
        XYChart.Series<String, Number> series = new XYChart.Series<>();
        for (Map.Entry<Integer, Integer> entry : noteCounts.entrySet()) {
            series.getData().add(new XYChart.Data<>(String.valueOf(entry.getKey()), entry.getValue()));
        }

        // Ajouter la série au graphique
        noteChart.getData().clear();
        noteChart.getData().add(series);
    }

    private void sendEmail(String to, String subject, String body) {
        final String username = "samer.zouaoui@esprit.tn"; // Remplacez par votre adresse e-mail
        final String password = "kzwy oixs fhqo hwhg"; // Remplacez par votre mot de passe

        // Configuration des propriétés pour l'envoi d'e-mail
        Properties props = new Properties();
        props.put("mail.smtp.auth", "true");
        props.put("mail.smtp.starttls.enable", "true");
        props.put("mail.smtp.host", "smtp.gmail.com"); // Utilisez le serveur SMTP de Gmail
        props.put("mail.smtp.port", "587");

        // Créer une session pour l'envoi d'e-mail
        Session session = Session.getInstance(props,
                new javax.mail.Authenticator() {
                    protected PasswordAuthentication getPasswordAuthentication() {
                        return new PasswordAuthentication(username, password);
                    }
                });

        try {
            // Créer un message e-mail
            Message message = new MimeMessage(session);
            message.setFrom(new InternetAddress(username));
            message.setRecipients(Message.RecipientType.TO, InternetAddress.parse(to));
            message.setSubject(subject);
            message.setText(body);

            // Envoyer l'e-mail
            Transport.send(message);

            System.out.println("E-mail envoyé avec succès à : " + to);
        } catch (MessagingException e) {
            e.printStackTrace();
            Alert alert = new Alert(Alert.AlertType.ERROR, "Erreur lors de l'envoi de l'e-mail. Veuillez réessayer.");
            alert.show();
        }
    }

    public class PDFGenerator {

        public static void generateAvisPDF(List<Avis> avisList, String filePath) {
            // Créer un document PDF
            Document document = new Document();

            try {
                // Créer un écrivain PDF pour écrire dans le fichier
                PdfWriter.getInstance(document, new FileOutputStream(filePath));

                // Ouvrir le document
                document.open();

                // Ajouter un titre
                document.add(new Paragraph("Liste des Avis\n\n"));

                // Ajouter chaque avis dans le document
                for (Avis avis : avisList) {
                    document.add(new Paragraph("ID Avis: " + avis.getIdAvis()));
                    document.add(new Paragraph("Utilisateur ID: " + avis.getUtilisateurId()));
                    document.add(new Paragraph("Événement ID: " + avis.getIdEvent()));
                    document.add(new Paragraph("Note: " + avis.getNote()));
                    document.add(new Paragraph("Commentaire: " + avis.getCommentaire()));
                    document.add(new Paragraph("Date de création: " + avis.getDateCreation()));
                    document.add(new Paragraph("\n")); // Ajouter un espace entre les avis
                }

                // Fermer le document
                document.close();

                System.out.println("PDF généré avec succès : " + filePath);
            } catch (DocumentException | IOException e) {
                e.printStackTrace();
                System.err.println("Erreur lors de la génération du PDF : " + e.getMessage());
            }
        }
    }

    @FXML
    public void generatePDF() {
        // Récupérer la liste des avis
        List<Avis> avisList = avisServiceUser.getAvis();

        // Chemin du fichier PDF à générer
        String filePath = "liste_avis.pdf";

        // Générer le PDF
        PDFGenerator.generateAvisPDF(avisList, filePath);

        // Afficher un message de confirmation
        Alert alert = new Alert(Alert.AlertType.INFORMATION, "PDF généré avec succès : " + filePath);
        alert.show();
    }
    @FXML
    public void supprimerAvis() {
        try {
            int idAvis = Integer.parseInt(idAvisField.getText()); // Récupérer l'ID de l'avis

            // Appeler la méthode de service pour supprimer l'avis
            avisServiceUser.supprimerAvis(idAvis);

            // Rafraîchir la TableView
            afficherAvis();
        } catch (NumberFormatException e) {
            Alert alert = new Alert(Alert.AlertType.ERROR, "Veuillez entrer un ID valide.");
            alert.show();
        }

    }
    @FXML
    public void modifierAvis() {
        try {
            int idAvis = Integer.parseInt(idAvisField.getText()); // Récupérer l'ID de l'avis
            String nouveauCommentaire = commentaireField.getText(); // Récupérer le nouveau commentaire
            int nouvelleNote = noteChoiceBox.getValue(); // Récupérer la nouvelle note

            // Créer un objet Avis avec les nouvelles données
            Avis avis = new Avis();
            avis.setIdAvis(idAvis);
            avis.setNote(nouvelleNote);
            avis.setCommentaire(nouveauCommentaire);

            // Appeler la méthode de service pour mettre à jour l'avis
            avisServiceUser.modifierAvis(avis);

            // Rafraîchir la TableView
            afficherAvis();
        } catch (NumberFormatException e) {
            Alert alert = new Alert(Alert.AlertType.ERROR, "Veuillez entrer un ID valide.");
            alert.show();
        }
    }

}