import lombok.AllArgsConstructor;
import lombok.Getter;
import java.util.Date;


public class Etudiants {
    private int id;
    private String nom;
    private String prenom;
    private Date dateNaissance;
    private String telephone;
    private String groupe;
    private String Tuteur;

    public Etudiants(String nom, String prenom, Date dateNaissance, String telephone, String groupe, String tuteur){
        this.nom = nom;
        this.id = id;
        this.prenom = prenom;
        this.dateNaissance = dateNaissance;
        this.groupe = groupe;
        this.Tuteur = tuteur;
    }
    public int getId() {
        return id;
    }
    public String getNom() {
        return nom;
    }
    public String getPrenom() {
        return prenom;
    }

    public Date getDateNaissance() {
        return dateNaissance;
    }

    public String getGroupe() {
        return groupe;
    }

    public String getTelephone() {
        return telephone;
    }

    public String getTuteur() {
        return Tuteur;
    }
}


