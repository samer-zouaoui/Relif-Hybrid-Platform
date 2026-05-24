package Controllers;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.event.ActionEvent;
import model.UserProfil;
import service.UserProfilServiceUser;
import service.UserServiceUser; // Service pour récupérer les utilisateurs

import java.util.List;

public class AfficherUserProfil {

    @FXML
    private ListView<String> listViewProfils;

    @FXML
    private TextField idProfilSupp;

    @FXML
    private TextField idProfilModif;

    @FXML
    private TextField descriptionModif;

    @FXML
    private TextField preferanceModif;

    @FXML
    private ComboBox<Integer> comboBoxUserId; // ComboBox pour sélectionner l'ID utilisateur

    private UserProfilServiceUser userProfilService = new UserProfilServiceUser();
    private UserServiceUser userService = new UserServiceUser(); // Ajout du service pour récupérer les utilisateurs
    private ObservableList<UserProfil> profilData = FXCollections.observableArrayList();

    @FXML
    public void initialize() {
        // Charger les profils existants
        List<UserProfil> profils = userProfilService.display();
        ObservableList<String> profilList = FXCollections.observableArrayList();

        for (UserProfil p : profils) {
            profilList.add("ID: " + p.getId_profil() + " - Description: " + p.getDescription() + " - Préférence: " + p.getPreferance());
            profilData.add(p);
        }

        listViewProfils.setItems(profilList);

        // Charger les IDs des utilisateurs dans le ComboBox
        List<Integer> userIds = userService.getAllUserIds(); // Suppose que UserService a une méthode getAllUserIds()
        comboBoxUserId.setItems(FXCollections.observableArrayList(userIds));

        // Gérer la sélection d'un profil dans la ListView
        listViewProfils.setOnMouseClicked(event -> {
            int index = listViewProfils.getSelectionModel().getSelectedIndex();
            if (index >= 0) {
                UserProfil selectedProfil = profilData.get(index);

                idProfilSupp.setText(String.valueOf(selectedProfil.getId_profil()));
                idProfilModif.setText(String.valueOf(selectedProfil.getId_profil()));
                descriptionModif.setText(selectedProfil.getDescription());
                preferanceModif.setText(selectedProfil.getPreferance());
                comboBoxUserId.setValue(selectedProfil.getId_user()); // Sélectionner l'ID utilisateur actuel

                idProfilModif.setEditable(false);
            }
        });
    }

    @FXML
    void supprimer(ActionEvent event) {
        String idText = idProfilSupp.getText();
        if (!idText.isEmpty()) {
            int id = Integer.parseInt(idText);
            userProfilService.delete(id);
            refreshList();
        }
    }

    @FXML
    void modifier(ActionEvent event) {
        if (!idProfilModif.getText().isEmpty()) {
            int id = Integer.parseInt(idProfilModif.getText());
            String description = descriptionModif.getText();
            String preferance = preferanceModif.getText();
            Integer id_user = comboBoxUserId.getValue(); // Récupérer l'ID utilisateur sélectionné

            if (id_user == null) {
                System.out.println("Veuillez sélectionner un utilisateur.");
                return;
            }

            UserProfil updatedProfil = new UserProfil(id, description, preferance, id_user);
            userProfilService.update(updatedProfil);
            refreshList();
        }
    }

    private void refreshList() {
        profilData.clear();
        listViewProfils.getItems().clear();
        initialize();
    }
}
