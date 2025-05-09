package gruppeO.backend.benutzerverwaltung.userprofile;

import gruppeO.backend.benutzerverwaltung.User;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;

@Entity
public class Driver extends User {

    @Enumerated(EnumType.STRING)
    private CarClass carClass;

    public Driver() {}

    public CarClass getCarClass() {
        return carClass;
    }

    public void setCarClass(CarClass carClass) {this.carClass = carClass;}
}
