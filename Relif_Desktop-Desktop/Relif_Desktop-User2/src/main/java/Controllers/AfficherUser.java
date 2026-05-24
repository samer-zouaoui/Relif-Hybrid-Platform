package Controllers;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;
import javafx.event.ActionEvent;
import javafx.scene.control.TextFormatter;
import javafx.util.converter.IntegerStringConverter;
import model.User;
import service.UserServiceUser;

import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

public class AfficherUser {

    @FXML
    private ListView<String> listViewUsers;

    @FXML
    private TextField idsupp;

    @FXML
    private TextField idmodif;

    @FXML
    private TextField nommodif;

    @FXML
    private TextField prenommodif;

    @FXML
    private TextField emailmodif;

    @FXML
    private TextField nummodif;

    @FXML
    private TextField adressemodif;

    @FXML
    private TextField agemodif;

    @FXML
    private TextField pointmodif;

    @FXML
    private TextField pwmodif;

    @FXML
    private TextField searchField; // Champ de recherche

    private UserServiceUser us = new UserServiceUser();
    private ObservableList<User> userData = FXCollections.observableArrayList();
    private Date dateInscri;

    @FXML
    public void initialize() {
        // Initialiser la liste des utilisateurs
        refreshList();

        // Ajouter un écouteur sur le champ de recherche
        searchField.textProperty().addListener((observable, oldValue, newValue) -> {
            filterUsers(newValue);
        });

        // Configurer la ListView pour afficher les utilisateurs
        listViewUsers.setOnMouseClicked(event -> {
            int index = listViewUsers.getSelectionModel().getSelectedIndex();
            if (index >= 0) {
                User selectedUser = userData.get(index);
                populateFields(selectedUser);
            }
        });
    }

    private void refreshList() {
        List<User> users = us.display();
        userData.clear();
        userData.addAll(users);
        updateListView(users);
    }

    private void updateListView(List<User> users) {
        ObservableList<String> userList = FXCollections.observableArrayList();
        for (User u : users) {
            userList.add("ID: " + u.getId_user() + " - Nom: " + u.getNom_user() + " - Prénom: " + u.getPrenom_user());
        }
        listViewUsers.setItems(userList);
    }

    private void filterUsers(String searchText) {
        List<User> filteredUsers = userData.stream()
                .filter(user -> user.getNom_user().toLowerCase().contains(searchText.toLowerCase()) ||
                        user.getPrenom_user().toLowerCase().contains(searchText.toLowerCase()) ||
                        user.getEmail_user().toLowerCase().contains(searchText.toLowerCase()))
                .collect(Collectors.toList());
        updateListView(filteredUsers);
    }

    private void populateFields(User user) {
        idsupp.setText(String.valueOf(user.getId_user()));
        idmodif.setText(String.valueOf(user.getId_user()));
        nommodif.setText(user.getNom_user());
        prenommodif.setText(user.getPrenom_user());
        emailmodif.setText(user.getEmail_user());
        nummodif.setText(user.getNum_user());
        adressemodif.setText(user.getAdresse_user());
        agemodif.setText(String.valueOf(user.getAge_user()));
        pointmodif.setText(String.valueOf(user.getPoint_user()));
        pwmodif.setText(user.getPw_user());
        dateInscri = user.getDate_inscri();
        idmodif.setEditable(false);
    }

    @FXML
    void supprimer(ActionEvent event) {
        String idText = idsupp.getText();
        if (!idText.isEmpty()) {
            int id = Integer.parseInt(idText);
            us.delete(id);
            refreshList();
        }
    }

    @FXML
    void modifier(ActionEvent event) {
        if (!idmodif.getText().isEmpty()) {
            int id = Integer.parseInt(idmodif.getText());
            String nom = nommodif.getText();
            String prenom = prenommodif.getText();
            String email = emailmodif.getText();
            String num = nummodif.getText();
            String adresse = adressemodif.getText();
            int age = Integer.parseInt(agemodif.getText());
            int points = Integer.parseInt(pointmodif.getText());
            String password = pwmodif.getText();

            User updatedUser = new User(id, nom, prenom, email, num, adresse, age, points, password, dateInscri);
            us.update(updatedUser);
            refreshList();
        }
    }
}