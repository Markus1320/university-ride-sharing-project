package gruppeO.backend.benutzerverwaltung.userprofile;

import gruppeO.backend.benutzerverwaltung.Role;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/drivers")
@CrossOrigin(origins = "http://localhost:4200")
public class DriverController {
    private DriverService driverService;

    public DriverController(DriverService driverService) { this.driverService = driverService; }

    @GetMapping
    public List<Driver> getDrivers() { return driverService.getAllDrivers(); }

    @GetMapping("/driver/{username}")
    public List<Driver> getDriversByUsername(@PathVariable String username) {
        return driverService.getDriversByUsername(username);
    }

    @PostMapping
    public Driver saveDriver(@RequestBody Driver driver) {
        driver.setRole(Role.DRIVER);
        return driverService.saveDriver(driver);
    }

}
