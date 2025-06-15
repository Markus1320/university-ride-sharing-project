package gruppeO.backend.RideHistory;


import gruppeO.backend.benutzerverwaltung.User;
import gruppeO.backend.benutzerverwaltung.UserDTO;
import gruppeO.backend.benutzerverwaltung.UserService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


import java.security.Principal;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/RideHistory")
public class RideHistoryController {
    private final RideHistoryService Historyservice;
    private final UserService Userservice;

    public RideHistoryController(RideHistoryService Historyservice, UserService Userservice) {
        this.Historyservice = Historyservice;
        this.Userservice = Userservice;
    }

    @GetMapping("/history")
    public ResponseEntity<List<RideHistoryDTO>> getHistory(Principal principal){
            //Principal principal) {
        Optional<User> user = Userservice.getUserByUsername(principal.getName());

        if (user.isPresent()) {
            List<RideHistoryDTO> trips = Historyservice.findTrips(user.get());
            return new ResponseEntity<>(trips, HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    @PostMapping("/submitRating")
    public ResponseEntity<String> submitRating(@RequestParam int rating,long id, Principal principal) {
//@RequestParam long id,
        Optional<User> userOpt = Userservice.getUserByUsername(principal.getName());
        if (userOpt.isEmpty()) {
            return new ResponseEntity<>("Username nicht gefunden", HttpStatus.NOT_FOUND);
        }
        try {
            User user = userOpt.get();
            UserDTO userDTO = Userservice.toDTO(user);
           Historyservice.submitRating( rating,id, userDTO);
            return new ResponseEntity<>("Erfolgreich bewertet", HttpStatus.OK);
        }
        catch (Exception e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.NOT_FOUND);
        }
    }


}
