package gruppeO.backend.RideRequest;
import gruppeO.backend.benutzerverwaltung.User;
import gruppeO.backend.benutzerverwaltung.UserDTO;
import gruppeO.backend.benutzerverwaltung.UserService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.security.Principal;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/RideRequest")
@CrossOrigin(origins = "http://localhost:4200")

public class RideRequestController {
    private final RideRequestService rideRequestService;
    private final UserService userservice;

    public RideRequestController(RideRequestService rideRequestService, UserService userservice) {
        this.rideRequestService = rideRequestService;
        this.userservice = userservice;
    }

    //Anfrage

    @PostMapping ("/create")
    public ResponseEntity<String> createRideRequest(@RequestBody RideRequestDTO rideRequest,Principal principal){
       Optional <User>userOpt  = userservice.getUserByUsername(principal.getName());
       if(userOpt.isEmpty()){
           return new ResponseEntity<>("Username nicht gefunden", HttpStatus.NOT_FOUND);
       }
       User user= userOpt.get();

        try {

        this.rideRequestService.createRideRequest(rideRequest, user);
            return new ResponseEntity<>("Ihre Fahranfrage wurde erfolgreich erstellt!", HttpStatus.OK);
        } catch (validateRideRequestException e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.BAD_REQUEST);
        }



}

    @GetMapping("/active")
    public ResponseEntity<RideRequestDTO> getActiveRideRequest(Principal principal){


           Optional<User> user= userservice.getUserByUsername(principal.getName());

            if (user.isPresent()) {
               User userRideRequest = user.get();
              UserDTO userRideRequestDto= userservice.toDTO(userRideRequest);
               RideRequestDTO rideRequestDTO =rideRequestService.activeRideRequest(userRideRequestDto);
              if (rideRequestDTO!=null) {
                  return new ResponseEntity<>(rideRequestDTO, HttpStatus.OK);
              }
              else {
                  return new ResponseEntity<>(HttpStatus.NO_CONTENT);
              }

                }
            else {
                    return new ResponseEntity<>(HttpStatus.NOT_FOUND);

            }
        
    }

     @DeleteMapping("/delete")
    public ResponseEntity<String> deleteRideRequest(Principal principal) {
         Optional<User> user = userservice.getUserByUsername(principal.getName());
         if (user.isPresent()) {
             try {
                 User userRequest = userservice.getUserByUsername(principal.getName()).get();
                 this.rideRequestService.deleteRideRequest(userRequest);

                 return new ResponseEntity<>("Ihre Fahranfrage wurde erfolgreich gelöscht", HttpStatus.OK);
             } catch (Exception e) {
                 return new ResponseEntity<>("Keine aktive Fahranfrage vorhanden", HttpStatus.BAD_REQUEST);
             }
         }
         return new ResponseEntity<>("Username nicht gefunden", HttpStatus.NOT_FOUND);
     }

     //Liste

    @GetMapping("/all/{driverLat}/{driverLng}")
    public ResponseEntity<List<RideRequestDTO>> getAllRideRequestDTO(@PathVariable double driverLat, @PathVariable double driverLng) {
        List<RideRequestDTO> rideRequestDto = rideRequestService.getAllRideRequestDTO(driverLat, driverLng);
        return ResponseEntity.ok(rideRequestDto);

    }



}
