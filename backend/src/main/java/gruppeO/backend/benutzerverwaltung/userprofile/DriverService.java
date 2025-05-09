package gruppeO.backend.benutzerverwaltung.userprofile;

import gruppeO.backend.benutzerverwaltung.Role;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class DriverService {

    private final DriverRepository driverRepository;
    //private CalculateRating calculateRating = new CalculateRating();

    public DriverService(DriverRepository driverRepository) {this.driverRepository = driverRepository;}

    public List<Driver> getAllDrivers() { return driverRepository.findAll(); }

    public List<Driver> getDriversByUsername(String username) {
        return driverRepository.findAllByUsername(username);
    }

    public Optional<Driver> getDriverByUsername(String username) {
        return driverRepository.findByUsername(username);
    }

    public Driver saveDriver(Driver driver) {
        driver.setRole(Role.DRIVER);
        return driverRepository.save(driver);
    }


}
