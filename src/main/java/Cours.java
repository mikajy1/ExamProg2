import java.util.Date;
import lombok.AllArgsConstructor;
import lombok.Getter;

public class Cours {
    private  int id;
    private  String label;
    private  int credits;
    private String enseignant;

    public Cours(){
        this.id = id;
        this.label = label;
        this.credits = credits;
        this.enseignant = enseignant;
    }

}
