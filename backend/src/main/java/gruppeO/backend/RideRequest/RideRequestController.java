package gruppeO.backend.RideRequest;

import gruppeO.backend.benutzerverwaltung.User;
import org.springframework.data.repository.query.Param;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/api/RideRequest")
//@RequestMapping("/api/auth/RideRequest")
public class RideRequestController {
    private final RideRequestService rideRequestService;

    public RideRequestController(RideRequestService rideRequestService) {
        this.rideRequestService = rideRequestService;
    }

    //Anfrage

    @PostMapping ("/create")
    public ResponseEntity<String> createRideRequest(@RequestBody RideRequestDTO rideRequest,@AuthenticationPrincipal User user){

        try {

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
    public ResponseEntity<String> getActiveRideRequest(@AuthenticationPrincipal User user){

        {
            Optional<RideRequest> result= rideRequestService.activeRideRequest(user);
            //Optional<RideRequest> result = rideRequestService.activeRideRequest(testUser);
            if (result.isPresent()) {
                return new ResponseEntity<>("Sie haben eine aktive Fahranfrage", HttpStatus.OK);
            } else {
                return new ResponseEntity<>("Sie haben keine aktive Fahranfrage", HttpStatus.OK);
            }
        }
    }

     @DeleteMapping("/delete")
    public ResponseEntity<String> deleteRideRequest( @AuthenticationPrincipal User user){

        try{
            this.rideRequestService.deleteRideRequest(user);
            //this.rideRequestService.deleteRideRequest(testUser);
            return new ResponseEntity<>("Ihre Fahranfrage wurde erfolgreich gelöscht",HttpStatus.OK);
        }
        catch(Exception e){
            return new ResponseEntity<>("Keine aktive Fahranfrage vorhanden", HttpStatus.OK);
        }
     }










}
