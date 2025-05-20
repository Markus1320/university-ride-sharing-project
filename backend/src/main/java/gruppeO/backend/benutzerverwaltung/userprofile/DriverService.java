package gruppeO.backend.benutzerverwaltung.userprofile;

import org.springframework.stereotype.Service;

//Service Klasse (Business Layer)
@Service
public class DriverService {

    //Verbindung zur DriverRepository
    private final DriverRepository driverRepository;

    public DriverService(DriverRepository driverRepository) {this.driverRepository = driverRepository;}

    //erstellt ein neues DriverDTO-Objekt (new DriverDTO()),
    //kopiert dann ausgewählte Felder aus dem Driver-Objekt,
    //und gibt das DTO zurück.
    public DriverProfileDTO toDTO(Driver driver) {
        DriverProfileDTO dto = new DriverProfileDTO(driver);
        dto.setUsername(driver.getUsername());
        dto.setRole(driver.getRole());
        dto.setFirstName(driver.getFirstName());
        dto.setLastName(driver.getLastName());
        dto.setEmail(driver.getEmail());
        dto.setBirthDate(driver.getBirthDate());
        dto.setProfilePictureFile(driver.getProfilePictureFile());
        dto.setRating(driver.getRating());
        dto.setTotalRides(driver.getTotalRides());
        dto.setCarClass(driver.getCarClass());
        return dto;
    }
}
