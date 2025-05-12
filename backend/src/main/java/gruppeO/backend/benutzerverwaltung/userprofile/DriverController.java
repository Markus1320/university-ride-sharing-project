//package gruppeO.backend.benutzerverwaltung.userprofile;
//
//import gruppeO.backend.benutzerverwaltung.Role;
//import org.springframework.http.HttpStatus;
//import org.springframework.http.ResponseEntity;
//import org.springframework.web.bind.annotation.*;
//
//import java.util.List;
//import java.util.Optional;
//
//@RestController
//@RequestMapping("/api/drivers")
//@CrossOrigin(origins = "http://localhost:4200")
//public class DriverController {
//    private DriverService driverService;
//
//    public DriverController(DriverService driverService) { this.driverService = driverService; }
//
//    @GetMapping
//    public List<Driver> getDrivers() { return driverService.getAllDrivers(); }
//
//    @GetMapping("/driver/{username}")
//    public List<Driver> getDriversByUsername(@PathVariable String username) {
//        return driverService.getDriversByUsername(username);
//    }
//
//    @PostMapping
//    public Driver saveDriver(@RequestBody Driver driver) {
//        driver.setRole(Role.DRIVER);
//        return driverService.saveDriver(driver);
//    }
//
//    @GetMapping("/profile/{username}")
//    public ResponseEntity<?> getDriverProfile(@PathVariable String username) {
//        Optional<Driver> optionalDriver = driverService.getDriverByUsername(username);
//
//        if (optionalDriver.isPresent()) {
//            Driver driver = optionalDriver.get();
//            DriverProfileDTO dto = new DriverProfileDTO(driver);
//            return ResponseEntity.ok(dto);
//        } else {
//            return ResponseEntity.status(HttpStatus.NOT_FOUND)
//                    .body("Driver with username '" + username + "' not found.");
//        }
//    }
//
//
//}
