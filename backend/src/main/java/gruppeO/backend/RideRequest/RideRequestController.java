package gruppeO.backend.RideRequest;

import gruppeO.backend.benutzerverwaltung.User;
import gruppeO.backend.benutzerverwaltung.UserService;

import org.springframework.data.repository.query.Param;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.util.Optional;

@RestController
@RequestMapping("/api/RideRequest")
@CrossOrigin(origins = "http://localhost:4200")
//@RequestMapping("/api/auth/RideRequest")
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

       // @AuthenticationPrincipal
        try {
        // User testUser=new User();
        // testUser.setUsername("testuser");
        //         testUser.setId(1L);
        //
        //
        User user  = userservice.getUserByUsername(principal.getName()).get();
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
    public ResponseEntity<String> getActiveRideRequest(Principal principal){


        {
           /* User testUser=new User();
            testUser.setUsername("testuser");
            testUser.setId(1L);*/
            User user  = userservice.getUserByUsername(principal.getName()).get();
            Optional<RideRequest> result= rideRequestService.activeRideRequest(user);

            if (result.isPresent()) {
                return new ResponseEntity<>("Sie haben eine aktive Fahranfrage", HttpStatus.OK);
            } else {
                return new ResponseEntity<>("Sie haben keine aktive Fahranfrage", HttpStatus.OK);
            }
        }
    }

     @DeleteMapping("/delete")
    public ResponseEntity<String> deleteRideRequest(@AuthenticationPrincipal User user){

        try{
            /*User testUser=new User();
            testUser.setUsername("testuser");
            testUser.setId(1L);*/
            this.rideRequestService.deleteRideRequest(user);
            //this.rideRequestService.deleteRideRequest(testUser);
            return new ResponseEntity<>("Ihre Fahranfrage wurde erfolgreich gelöscht",HttpStatus.OK);
        }
        catch(Exception e){
            return new ResponseEntity<>("Keine aktive Fahranfrage vorhanden", HttpStatus.OK);
        }
     }

}
