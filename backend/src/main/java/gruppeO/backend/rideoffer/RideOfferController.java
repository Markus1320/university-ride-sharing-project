package gruppeO.backend.rideoffer;

import gruppeO.backend.RideRequest.RideRequestService;
import gruppeO.backend.benutzerverwaltung.User;
import gruppeO.backend.benutzerverwaltung.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.util.List;

@RestController
@RequestMapping("/api/offer")
@CrossOrigin(origins = "http://localhost:4200")
public class RideOfferController {
    private final RideOfferService rideOfferService;
    private final RideRequestService rideRequestService;
    private final UserService userService;

    public RideOfferController(RideOfferService rideOfferService, RideRequestService rideRequestService, UserService userService) {
        this.rideOfferService = rideOfferService;
        this.rideRequestService = rideRequestService;
        this.userService = userService;
    }

    // Angebot erstellen
    @PostMapping("/create")
    public ResponseEntity<?> createOffer(@RequestParam Long rideRequestId, Principal principal) {
        User driver = userService.getUserByUsername(principal.getName()).orElseThrow();
        var rideRequest = rideRequestService.getById(rideRequestId).orElseThrow();
        RideOffer offer = rideOfferService.createOffer(driver, rideRequest);
        return ResponseEntity.ok(offer);
    }

    // Angebote zu einer Fahranfrage listen
    @GetMapping("/by-ride-request")
    public ResponseEntity<List<RideOffer>> getOffers(@RequestParam Long rideRequestId) {
        return ResponseEntity.ok(rideOfferService.getOffersByRideRequest(rideRequestId));
    }

    // Angebot annehmen
    @PostMapping("/accept")
    public ResponseEntity<?> acceptOffer(@RequestParam Long offerId, Principal principal) {
        User customer = userService.getUserByUsername(principal.getName()).orElseThrow();
        RideOffer offer = rideOfferService.acceptOffer(offerId, customer);
        return ResponseEntity.ok(offer);
    }

    // Angebot ablehnen
    @PostMapping("/reject")
    public ResponseEntity<?> rejectOffer(@RequestParam Long offerId, Principal principal) {
        User customer = userService.getUserByUsername(principal.getName()).orElseThrow();
        RideOffer offer = rideOfferService.rejectOffer(offerId, customer);
        return ResponseEntity.ok(offer);
    }

    // Angebot zurückziehen
    @DeleteMapping("/withdraw")
    public ResponseEntity<?> withdrawOffer(@RequestParam Long offerId, Principal principal) {
        User driver = userService.getUserByUsername(principal.getName()).orElseThrow();
        rideOfferService.withdrawOffer(offerId, driver);
        return ResponseEntity.ok("Angebot wurde zurückgezogen");
    }

    // Status eines Angebots abfragen
    @GetMapping("/status")
    public ResponseEntity<?> getOfferStatus(@RequestParam Long offerId) {
        return ResponseEntity.ok(rideOfferService.getOfferStatus(offerId));
    }
}