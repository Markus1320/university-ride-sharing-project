package gruppeO.backend.benutzerverwaltung.userprofile;

import gruppeO.backend.benutzerverwaltung.User;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;

//Mit User über Fremdschlüssel verbunden
@Entity
public class Driver extends User {

    //Attribute für Driver (Autoklasse)
    @Enumerated(EnumType.STRING)
    private CarClass carClass;

    //Leerer Konstruktor für JPA
    public Driver() {}

    //Getter und Sette
    public CarClass getCarClass() {
        return carClass;
    }

    public void setCarClass(CarClass carClass) {this.carClass = carClass;}
}
