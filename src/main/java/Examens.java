
import lombok.AllArgsConstructor;

import java.time.LocalDate;
import java.util.Date;

@AllArgsConstructor
public class Examens {
    private int id;
    private String titre;
    private String Cours;
    private Date DaHeExamen;
    private int coeeficient;


    public Examens() {
        this.id = id;
        this.titre = titre;
        this.Cours = Cours;
        this.DaHeExamen = DaHeExamen;
        this.coeeficient = coeeficient;
    }

        public int getId () {
            return id;
        }

        public String getTitre () {
            return titre;
        }

        public String getCours () {
            return Cours;
        }

        public Date getDaHeExamen () {
            return DaHeExamen;
        }

        public int getCoeeficient () {
            return coeeficient;
        }
        public double getNotefinal(){
        return valeur + valeur1;
        }
    }
