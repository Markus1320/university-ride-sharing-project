package gruppeO.backend.rideoffer;

import gruppeO.backend.RideRequest.RideRequest;
import gruppeO.backend.RideRequest.RideRequestService;
import gruppeO.backend.benutzerverwaltung.User;
import gruppeO.backend.benutzerverwaltung.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.security.Principal;
import java.util.List;

@RestController
@RequestMapping("/api/offer")
public class RideOfferController {
    private final RideOfferService rideOfferService;
    private final RideRequestService rideRequestService;
    private final UserService userService;

    public RideOfferController( RideOfferService rideOfferService, UserService userService, RideRequestService rideRequestService) {
        this.rideOfferService = rideOfferService;
        this.userService = userService;
        this.rideRequestService = rideRequestService;
    }

    @PostMapping("/create")
    public ResponseEntity<RideOfferDTO> createOffer(@RequestParam Long rideRequestId, Principal principal) {
        User fahrerRQ = userService.getUserByUsername(principal.getName()).orElseThrow();
        RideRequest rideRequest = rideRequestService.getById(rideRequestId).orElseThrow();
        RideOfferDTO dto = rideOfferService.createOffer(fahrerRQ, rideRequest);
        return ResponseEntity.ok(dto);
    }

    @GetMapping("/by-ride-request")
    public ResponseEntity<List<RideOfferDTO>> getOffers(@RequestParam Long rideRequestId) {
        return ResponseEntity.ok(rideOfferService.getOffersByRideRequest(rideRequestId));
    }

    @PostMapping("/accept")
    public ResponseEntity<RideOfferDTO> acceptOffer(@RequestParam Long offerId, Principal principal) {
        User kundeRQ = userService.getUserByUsername(principal.getName()).orElseThrow();
        RideOfferDTO dto = rideOfferService.acceptOffer(offerId, kundeRQ);
        return ResponseEntity.ok(dto);
    }

    @PostMapping("/reject")
    public ResponseEntity<RideOfferDTO> rejectOffer(@RequestParam Long offerId, Principal principal) {
        User kundeRQ = userService.getUserByUsername(principal.getName()).orElseThrow();
        RideOfferDTO dto = rideOfferService.rejectOffer(offerId, kundeRQ);
        return ResponseEntity.ok(dto);
    }

    @DeleteMapping("/withdraw")
    public ResponseEntity<String> withdrawOffer(@RequestParam Long offerId, Principal principal) {
        User fahrerRQ = userService.getUserByUsername(principal.getName()).orElseThrow();
        rideOfferService.withdrawOffer(offerId, fahrerRQ);
        return ResponseEntity.ok("Angebot wurde zurückgezogen");
    }

    @GetMapping("/status")
    public ResponseEntity<OfferStatus> getOfferStatus(@RequestParam Long offerId) {
        return ResponseEntity.ok(rideOfferService.getOfferStatus(offerId));
    }
    @GetMapping("/current")
    public ResponseEntity<RideOfferDTO> getCurrentOffer(Principal principal) {
        User fahrerRQ = userService.getUserByUsername(principal.getName()).orElseThrow();
        RideOfferDTO dto = rideOfferService.getCurrentOfferForDriver(fahrerRQ);
        return ResponseEntity.ok(dto);
    }



    @GetMapping("/current-offers-by-ride-request")
    public ResponseEntity<List<RideOfferDTO>> getCurrentOffersByRideRequest(@RequestParam Long rideRequestId) {
        List<RideOfferDTO> currentOffers = rideOfferService.getCurrentOffersByRideRequest(rideRequestId);
        return ResponseEntity.ok(currentOffers);
    }

}
