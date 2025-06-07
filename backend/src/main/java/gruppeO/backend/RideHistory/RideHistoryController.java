package gruppeO.backend.RideHistory;


import gruppeO.backend.benutzerverwaltung.User;
import gruppeO.backend.benutzerverwaltung.UserService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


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


}
