package gruppeO.backend.benutzerverwaltung;

import jakarta.persistence.*;

@Entity
public class Bewertung {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private int wert;

    @ManyToOne
    private User user;

    public Bewertung() {}

    public Bewertung(Long id, int wert) {
        this.id = id;
        this.wert = wert;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public int getWert() {
        return wert;
    }

    public void setWert(int wert) {
        if (wert < 0) {
            this.wert = 0;
        } else if (wert > 5) {
            this.wert = 5;
        } else {
            this.wert = wert;
        }
    }

}
