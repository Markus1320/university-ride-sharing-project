package gruppeO.backend.benutzerverwaltung.userprofile;

import gruppeO.backend.benutzerverwaltung.UserDTO;


//DTO, Data Transfer Objects: Zur datenübergabe zwischen Schichten
public class DriverProfileDTO extends UserDTO {

    //Attribut nur für Fahrer
    private CarClass carClass;

    //Konstruktor
    public DriverProfileDTO(Driver driver) {
        super(driver); //Ruft Konstruktor der Elternklasse auf, also von UserDto
        this.carClass = driver.getCarClass();
    }

    // Getter & Setter

    public CarClass getCarClass() {
        return carClass;
    }

    public void setCarClass(CarClass carClass) {
        this.carClass = carClass;
    }

}
