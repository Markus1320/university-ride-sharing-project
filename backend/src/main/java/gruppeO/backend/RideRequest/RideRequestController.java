package gruppeO.backend.RideRequest;
import gruppeO.backend.benutzerverwaltung.User;
import gruppeO.backend.benutzerverwaltung.UserService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.security.Principal;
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
            if(rideRequest.getStartDTO().length<2||rideRequest.getEndDTO().length<2) {
                throw new IllegalArgumentException("Bitte zwei gültige Korrdinaten eingeben.");
            }
        this.rideRequestService.createRideRequest(rideRequest, user);
            return new ResponseEntity<String>("Ihre Fahranfrage wurde erfolgreich erstellt!", HttpStatus.OK);
        } catch (IllegalArgumentException e) {
            return new ResponseEntity<String>(e.getMessage(), HttpStatus.BAD_REQUEST);
        } //catch (Exception e) {
           // return new ResponseEntity<>("Ihre Anfrage war fehlerhaft oder unvollständig. Bitte versuchen Sie es erneut", HttpStatus.BAD_REQUEST);
       // }
     catch (Exception e) {//neu
        e.printStackTrace();
        return new ResponseEntity<>("Fehler: " + e.getMessage(), HttpStatus.BAD_REQUEST);
    }

}

    @GetMapping("/active")
    public ResponseEntity<RideRequestDTO> getActiveRideRequest(Principal principal){

        {
            User user= userservice.getUserByUsername(principal.getName()).get();
            Optional<RideRequest> result= rideRequestService.activeRideRequest(user);

            if (result.isPresent()) {
                RideRequest rideRequest = result.get();

                RideRequestDTO rideRequestDTO = new RideRequestDTO(
                        new double[]{rideRequest.getStartLat(),rideRequest.getStartLng()},
                        new double []{rideRequest.getEndLat(), rideRequest.getEndLng()},rideRequest.isActive(),
                        rideRequest.getCarClass()
                );

                return new ResponseEntity<>(rideRequestDTO,HttpStatus.OK);
            } else {
                return new ResponseEntity<>(HttpStatus.NO_CONTENT);
            }
        }
    }

     @DeleteMapping("/delete")
    public ResponseEntity<String> deleteRideRequest(Principal principal){

        try{
            User user = userservice.getUserByUsername(principal.getName()).get();
            this.rideRequestService.deleteRideRequest(user);

            return new ResponseEntity<>("Ihre Fahranfrage wurde erfolgreich gelöscht",HttpStatus.OK);
        }
        catch(Exception e){
            return new ResponseEntity<>("Keine aktive Fahranfrage vorhanden", HttpStatus.OK);
        }
     }

}
