package model;

import java.util.Date;

public class User {
    private int id_user;
    private String nom_user;
    private String prenom_user;
    private String email_user;
    private String num_user;
    private String adresse_user;
    private int age_user;
    private int point_user;
    private String pw_user;
    private Date date_inscri;

    // Constructeur avec date_inscri
    public User(int id_user, String nom_user, String prenom_user, String email_user, String num_user, String adresse_user, int age_user, int point_user, String pw_user, Date date_inscri) {
        this.id_user = id_user;
        this.nom_user = nom_user;
        this.prenom_user = prenom_user;
        this.email_user = email_user;
        this.num_user = num_user;
        this.adresse_user = adresse_user;
        this.age_user = age_user;
        this.point_user = point_user;
        this.pw_user = pw_user;
        this.date_inscri = date_inscri;
    }

    public User() {

    }

    // Getters et Setters
    public int getId_user() {
        return id_user;
    }

    public void setId_user(int id_user) {
        this.id_user = id_user;
    }

    public String getNom_user() {
        return nom_user;
    }

    public void setNom_user(String nom_user) {
        this.nom_user = nom_user;
    }

    public String getPrenom_user() {
        return prenom_user;
    }

    public void setPrenom_user(String prenom_user) {
        this.prenom_user = prenom_user;
    }

    public String getEmail_user() {
        return email_user;
    }

    public void setEmail_user(String email_user) {
        this.email_user = email_user;
    }

    public String getNum_user() {
        return num_user;
    }

    public void setNum_user(String num_user) {
        this.num_user = num_user;
    }

    public String getAdresse_user() {
        return adresse_user;
    }

    public void setAdresse_user(String adresse_user) {
        this.adresse_user = adresse_user;
    }

    public int getAge_user() {
        return age_user;
    }

    public void setAge_user(int age_user) {
        this.age_user = age_user;
    }

    public int getPoint_user() {
        return point_user;
    }

    public void setPoint_user(int point_user) {
        this.point_user = point_user;
    }

    public String getPw_user() {
        return pw_user;
    }

    public void setPw_user(String pw_user) {
        this.pw_user = pw_user;
    }

    public Date getDate_inscri() {
        return date_inscri;
    }

    public void setDate_inscri(Date date_inscri) {
        this.date_inscri = date_inscri;
    }


}