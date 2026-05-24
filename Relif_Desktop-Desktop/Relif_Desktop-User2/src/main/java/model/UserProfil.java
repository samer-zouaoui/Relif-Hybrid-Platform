package model;

public class UserProfil {
    private int id_profil;
    private String description;
    private String preferance;
    private int id_user; // Clé étrangère vers la table `user`

    // Constructeurs
    public UserProfil() {}

    public UserProfil(int id_profil, String description, String preferance, int id_user) {
        this.id_profil = id_profil;
        this.description = description;
        this.preferance = preferance;
        this.id_user = id_user;
    }

    // Getters et Setters
    public int getId_profil() {
        return id_profil;
    }

    public void setId_profil(int id_profil) {
        this.id_profil = id_profil;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getPreferance() {
        return preferance;
    }

    public void setPreferance(String preferance) {
        this.preferance = preferance;
    }

    public int getId_user() {
        return id_user;
    }

    public void setId_user(int id_user) {
        this.id_user = id_user;
    }

    @Override
    public String toString() {
        return "UserProfil{" +
                "id_profil=" + id_profil +
                ", description='" + description + '\'' +
                ", preferance='" + preferance + '\'' +
                ", id_user=" + id_user +
                '}';
    }
}