package model;

import javafx.beans.property.*;

import java.sql.Timestamp;

public class Avis {
    private IntegerProperty idAvis = new SimpleIntegerProperty();
    private IntegerProperty utilisateurId = new SimpleIntegerProperty();
    private IntegerProperty idEvent = new SimpleIntegerProperty();
    private IntegerProperty note = new SimpleIntegerProperty();
    private StringProperty commentaire = new SimpleStringProperty();
    private ObjectProperty<Timestamp> dateCreation = new SimpleObjectProperty<>();

    // Constructeurs
    public Avis() {}

    public Avis(int utilisateurId, int idEvent, int note, String commentaire) {
        this.utilisateurId.set(utilisateurId);
        this.idEvent.set(idEvent);
        this.note.set(note);
        this.commentaire.set(commentaire);
    }

    // Getters et Setters pour les propriétés
    public IntegerProperty idAvisProperty() { return idAvis; }
    public IntegerProperty utilisateurIdProperty() { return utilisateurId; }
    public IntegerProperty idEventProperty() { return idEvent; }
    public IntegerProperty noteProperty() { return note; }
    public StringProperty commentaireProperty() { return commentaire; }
    public ObjectProperty<Timestamp> dateCreationProperty() { return dateCreation; }

    // Getters et Setters standards
    public int getIdAvis() { return idAvis.get(); }
    public void setIdAvis(int idAvis) { this.idAvis.set(idAvis); }

    public int getUtilisateurId() { return utilisateurId.get(); }
    public void setUtilisateurId(int utilisateurId) { this.utilisateurId.set(utilisateurId); }

    public int getIdEvent() { return idEvent.get(); }
    public void setIdEvent(int idEvent) { this.idEvent.set(idEvent); }

    public int getNote() { return note.get(); }
    public void setNote(int note) { this.note.set(note); }

    public String getCommentaire() { return commentaire.get(); }
    public void setCommentaire(String commentaire) { this.commentaire.set(commentaire); }

    public Timestamp getDateCreation() { return dateCreation.get(); }
    public void setDateCreation(Timestamp dateCreation) { this.dateCreation.set(dateCreation); }

    @Override
    public String toString() {
        return "Avis{" +
                "idAvis=" + idAvis.get() +
                ", utilisateurId=" + utilisateurId.get() +
                ", idEvent=" + idEvent.get() +
                ", note=" + note.get() +
                ", commentaire='" + commentaire.get() + '\'' +
                ", dateCreation=" + dateCreation.get() +
                '}';
    }
}