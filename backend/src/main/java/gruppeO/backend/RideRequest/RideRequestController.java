package gruppeO.backend.RideRequest;

import gruppeO.backend.benutzerverwaltung.User;
import org.springframework.data.repository.query.Param;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/api/RideRequest")
public class RideRequestController {
    private final RideRequestService rideRequestService;

    public RideRequestController(RideRequestService rideRequestService) {
        this.rideRequestService = rideRequestService;
    }

    //Anfrage
    @PutMapping(path = "/create")
    public ResponseEntity<String> createRideRequest(@RequestBody RideRequest rideRequest, User user) {
        try {
            this.rideRequestService.createRideRequest(rideRequest, user);
            return new ResponseEntity<String>("Ihre Fahranfrage wurde erfolgreich erstellt!", HttpStatus.OK);
        } catch (IllegalArgumentException e) {
            return new ResponseEntity<String>(e.getMessage(), HttpStatus.BAD_REQUEST);
        } catch (Exception e) {
            return new ResponseEntity<>("Ihre Anfrage war fehlerhaft oder unvollständig. Bitte versuchen Sie es erneut", HttpStatus.BAD_REQUEST);
        }
    }

    @GetMapping("/active")
    public ResponseEntity<String> getActiveRideRequest(User user){
       Optional<RideRequest> result= rideRequestService.activeRideRequest(user);
       if(result.isPresent()){
           return new ResponseEntity<>("Sie haben eine aktive Fahranfrage", HttpStatus.OK);
       }else {
           return  new ResponseEntity<>("Sie haben keine aktive Fahranfrage", HttpStatus.OK);
       }
        }


     @PutMapping("/delete")
    public ResponseEntity<String> deleteRideRequest(User user){
        try{
            this.rideRequestService.deleteRideRequest(user);
            return new ResponseEntity<>("Ihre Fahranfrage wurde erfolgreich gelöscht",HttpStatus.OK);
        }
        catch(Exception e){
            return new ResponseEntity<>("leider ist ein Fehler aufgetret", HttpStatus.BAD_REQUEST);
        }
     }










}
