package service;

import model.UserProfil;
import utils.MyDatabse;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class UserProfilServiceUser implements IService_User<UserProfil> {

    private Connection con;

    public UserProfilServiceUser() {
        con = MyDatabse.getInstance().getCon();
    }

    @Override
    public void add(UserProfil userProfil) {
        String sql = "INSERT INTO `userprofil` (`description`, `preferance`, `id_user`) VALUES (?, ?, ?)";

        try {
            PreparedStatement preparedStatement = con.prepareStatement(sql);
            preparedStatement.setString(1, userProfil.getDescription());
            preparedStatement.setString(2, userProfil.getPreferance());
            preparedStatement.setInt(3, userProfil.getId_user());

            preparedStatement.executeUpdate();
        } catch (SQLException e) {
            System.err.println("Erreur lors de l'ajout du profil utilisateur : " + e.getMessage());
        }
    }

    @Override
    public void update(UserProfil userProfil) {
        String sql = "UPDATE `userprofil` SET description = ?, preferance = ?, id_user = ? WHERE id_profil = ?";

        try {
            PreparedStatement preparedStatement = con.prepareStatement(sql);
            preparedStatement.setString(1, userProfil.getDescription());
            preparedStatement.setString(2, userProfil.getPreferance());
            preparedStatement.setInt(3, userProfil.getId_user());
            preparedStatement.setInt(4, userProfil.getId_profil());

            preparedStatement.executeUpdate();
        } catch (SQLException e) {
            System.err.println("Erreur lors de la mise à jour du profil utilisateur : " + e.getMessage());
        }
    }

    @Override
    public void delete(int id) {
        String sql = "DELETE FROM `userprofil` WHERE id_profil = ?";

        try {
            PreparedStatement preparedStatement = con.prepareStatement(sql);
            preparedStatement.setInt(1, id);
            preparedStatement.executeUpdate();
        } catch (SQLException e) {
            System.err.println("Erreur lors de la suppression du profil utilisateur : " + e.getMessage());
        }
    }

    @Override
    public List<UserProfil> display() {
        String query = "SELECT * FROM `userprofil`";
        List<UserProfil> userProfils = new ArrayList<>();

        try (Statement statement = con.createStatement();
             ResultSet rs = statement.executeQuery(query)) {

            while (rs.next()) {
                UserProfil userProfil = new UserProfil();
                userProfil.setId_profil(rs.getInt("id_profil"));
                userProfil.setDescription(rs.getString("description"));
                userProfil.setPreferance(rs.getString("preferance"));
                userProfil.setId_user(rs.getInt("id_user"));

                userProfils.add(userProfil);
            }
        } catch (SQLException e) {
            System.err.println("Erreur lors de la récupération des profils utilisateur : " + e.getMessage());
        }

        return userProfils;
    }

    // Méthode pour récupérer un profil par ID utilisateur
    public UserProfil getByUserId(int id_user) {
        String sql = "SELECT * FROM `userprofil` WHERE id_user = ?";
        UserProfil userProfil = null;

        try {
            PreparedStatement preparedStatement = con.prepareStatement(sql);
            preparedStatement.setInt(1, id_user);
            ResultSet rs = preparedStatement.executeQuery();

            if (rs.next()) {
                userProfil = new UserProfil();
                userProfil.setId_profil(rs.getInt("id_profil"));
                userProfil.setDescription(rs.getString("description"));
                userProfil.setPreferance(rs.getString("preferance"));
                userProfil.setId_user(rs.getInt("id_user"));
            }
        } catch (SQLException e) {
            System.err.println("Erreur lors de la récupération du profil utilisateur : " + e.getMessage());
        }

        return userProfil;
    }
}