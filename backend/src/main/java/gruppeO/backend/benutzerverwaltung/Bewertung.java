package gruppeO.backend.benutzerverwaltung;

import jakarta.persistence.*;

@Entity
public class Bewertung {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private int wert;

    @ManyToOne
    private User fahrer;
    @ManyToOne
    private User kunde;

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

    public User getFahrer() {
        return fahrer;
    }

    public void setFahrer(User fahrer) {
        this.fahrer = fahrer;
    }

    public User getKunde() {
        return kunde;
    }

    public void setKunde(User kunde) {
        this.kunde = kunde;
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
