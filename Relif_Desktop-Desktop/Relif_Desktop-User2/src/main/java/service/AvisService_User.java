package service;

import model.Avis;
import utils.MyDatabse;
import utils.SessionManager;
import java.sql.Statement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class AvisService_User {

    private Connection con;

    public AvisService_User() {
        con = MyDatabse.getInstance().getCon();
    }

    // Ajouter un avis en utilisant l'utilisateur connecté
    public void ajouterAvis(Avis avis) {
        // Récupérer l'utilisateur connecté
        Integer userId = SessionManager.getInstance().getUserId();

        if (userId == null) {
            System.out.println("Erreur : Aucun utilisateur connecté !");
            return;
        }

        // Insérer l'avis en associant l'utilisateur connecté
        String sql = "INSERT INTO avis (utilisateur_id, id_event, note, commentaire) VALUES (?, ?, ?, ?)";
        try (PreparedStatement stmt = con.prepareStatement(sql)) {
            stmt.setInt(1, userId);
            stmt.setInt(2, avis.getIdEvent());
            stmt.setInt(3, avis.getNote());
            stmt.setString(4, avis.getCommentaire());
            stmt.executeUpdate();
            System.out.println("Avis ajouté avec succès par l'utilisateur ID : " + userId);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // Récupérer la liste des avis
    public List<Avis> getAvis() {
        List<Avis> avisList = new ArrayList<>();
        String sql = "SELECT * FROM avis";

        try (Statement stmt = con.createStatement(); // Utilisation de try-with-resources
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                Avis avis = new Avis();
                avis.setIdAvis(rs.getInt("id_avis"));
                avis.setUtilisateurId(rs.getInt("utilisateur_id"));
                avis.setIdEvent(rs.getInt("id_event"));
                avis.setNote(rs.getInt("note"));
                avis.setCommentaire(rs.getString("commentaire"));
                avis.setDateCreation(rs.getTimestamp("date_creation"));
                avisList.add(avis);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return avisList;
    }

    // Supprimer un avis par son ID
    public void supprimerAvis(int idAvis) {
        String sql = "DELETE FROM avis WHERE id_avis = ?";
        try (PreparedStatement stmt = con.prepareStatement(sql)) {
            stmt.setInt(1, idAvis);
            int rowsDeleted = stmt.executeUpdate();
            if (rowsDeleted > 0) {
                System.out.println("Avis supprimé avec succès. ID : " + idAvis);
            } else {
                System.out.println("Aucun avis trouvé avec l'ID : " + idAvis);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // Mettre à jour un avis
    public void modifierAvis(Avis avis) {
        String sql = "UPDATE avis SET note = ?, commentaire = ? WHERE id_avis = ?";
        try (PreparedStatement stmt = con.prepareStatement(sql)) {
            stmt.setInt(1, avis.getNote());
            stmt.setString(2, avis.getCommentaire());
            stmt.setInt(3, avis.getIdAvis());
            int rowsUpdated = stmt.executeUpdate();
            if (rowsUpdated > 0) {
                System.out.println("Avis mis à jour avec succès. ID : " + avis.getIdAvis());
            } else {
                System.out.println("Aucun avis trouvé avec l'ID : " + avis.getIdAvis());
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}