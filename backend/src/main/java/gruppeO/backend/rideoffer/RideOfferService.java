package gruppeO.backend.rideoffer;

import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.messaging.simp.user.SimpUser;
import org.springframework.messaging.simp.user.SimpUserRegistry;
import org.springframework.stereotype.Service;
import gruppeO.backend.RideRequest.RideRequest;
import gruppeO.backend.RideRequest.RideRequestRepository;
import gruppeO.backend.RideRequest.RideRequestStatus;
import gruppeO.backend.benutzerverwaltung.User;
import gruppeO.backend.benutzerverwaltung.UserDTO;
import gruppeO.backend.benutzerverwaltung.UserService;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;


@Service
public class RideOfferService {
    private final RideOfferRepository offerRepository;
    private final RideRequestRepository rideRequestRepository;
    private final UserService userService;
    private final SimpMessagingTemplate simpMessagingTemplate;

    public RideOfferService(RideOfferRepository offerRepository, RideRequestRepository rideRequestRepository, UserService userService, SimpMessagingTemplate simpMessagingTemplate) {
        this.offerRepository = offerRepository;
        this.rideRequestRepository = rideRequestRepository;
        this.userService = userService;
        this.simpMessagingTemplate = simpMessagingTemplate;
    }

    // Angebot erstellen
    public RideOfferDTO createOffer(User fahrerRQ, RideRequest rideRequest) {
        Optional<RideOffer> existingOffer = offerRepository.findByFahrerRQAndRideRequest(fahrerRQ, rideRequest);
        if (existingOffer.isPresent()) {
            throw new IllegalStateException("Es existiert bereits ein Angebot für diese Fahranfrage von dir.");
        }
        RideOffer offer = new RideOffer(fahrerRQ, rideRequest, OfferStatus.PENDING);
        offer = offerRepository.save(offer);
        // Sendet notification an Kunden
        simpMessagingTemplate.convertAndSendToUser(rideRequest.getKundeRQ().getUsername(), "/topic/notifications", "NEW-RIDE-OFFER"); 
        return toDTO(offer);
    }

    // Angebote zu einer Fahranfrage listen
    public List<RideOfferDTO> getOffersByRideRequest(Long rideRequestId) {
        List<RideOffer> offers = offerRepository.findByRideRequestId(rideRequestId);
        return offers.stream().map(this::toDTO).toList();
    }

    // Angebot annehmen (Kunde nimmt Angebot eines Fahrers an)
    public RideOfferDTO acceptOffer(Long offerId, User kundeRQ) {
        RideOffer offer = offerRepository.findById(offerId)
                .orElseThrow(() -> new IllegalArgumentException("Angebot nicht gefunden"));

        // Nur der Kunde der Fahranfrage darf annehmen!
        if (!offer.getRideRequest().getKundeRQ().equals(kundeRQ)) {
            throw new IllegalStateException("Du darfst dieses Angebot nicht annehmen.");
        }

        // Status in RideOffer und RideRequest setzen
        offer.setStatus(OfferStatus.ACCEPTED);

        RideRequest request = offer.getRideRequest();
        request.setStatus(RideRequestStatus.ANGENOMMEN);
        request.setActive(true);
        rideRequestRepository.save(request);
        User fahrer = offer.getFahrerRQ();
        request.setFahrerRQ(fahrer);
        rideRequestRepository.save(request);
        // Sendet notification an Kunde
        simpMessagingTemplate.convertAndSendToUser(fahrer.getUsername(), "/topic/notifications", "RIDE-OFFER-ACCEPTED");
        simpMessagingTemplate.convertAndSend("/topic/driver", "SOME-RIDEREQUEST-ACCEPTED");
        // Alle anderen Angebote für diese Fahranfrage ablehnen
        List<RideOffer> offers = offerRepository.findByRideRequestId(request.getId());
        for (RideOffer o : offers) {
            if (!o.getId().equals(offerId)) {
                o.setStatus(OfferStatus.REJECTED);
                offerRepository.save(o);
            }
        }
        offerRepository.save(offer);
        return toDTO(offer);
    }

    // Angebot ablehnen
    public RideOfferDTO rejectOffer(Long offerId, User kundeRQ) {
        RideOffer offer = offerRepository.findById(offerId)
                .orElseThrow(() -> new IllegalArgumentException("Angebot nicht gefunden"));

        if (!offer.getRideRequest().getKundeRQ().equals(kundeRQ)) {
            throw new IllegalStateException("Du darfst dieses Angebot nicht ablehnen.");
        }

        offer.setStatus(OfferStatus.REJECTED);
        offerRepository.save(offer);
        return toDTO(offer);
    }

    // Angebot zurückziehen (vom Fahrer)
    public void withdrawOffer(Long offerId, User fahrerRQ) {
        RideOffer offer = offerRepository.findById(offerId)
                .orElseThrow(() -> new IllegalArgumentException("Angebot nicht gefunden"));

        if (!offer.getFahrerRQ().equals(fahrerRQ)) {
            throw new IllegalStateException("Du kannst nur deine eigenen Angebote zurückziehen.");
        }

        String kunde = offer.getRideRequest().getKundeRQ().getUsername();
        simpMessagingTemplate.convertAndSendToUser(kunde, "/topic/notifications", "RIDE-OFFER-WITHDRAWN");
        offerRepository.delete(offer);
    }

    // Status eines Angebots abfragen
    public OfferStatus getOfferStatus(Long offerId) {
        return offerRepository.findById(offerId)
                .map(RideOffer::getStatus)
                .orElse(null);
    }

    // --- WICHTIG: DTO-Konverter ---
    public RideOfferDTO toDTO(RideOffer offer) {
        UserDTO driverDTO = new UserDTO(offer.getFahrerRQ());
        return new RideOfferDTO(
                offer.getId(),
                offer.getRideRequest().getId(),
                driverDTO,
                offer.getStatus() == OfferStatus.ACCEPTED,// active = true wenn angenommen
                offer.getStatus()
        );
    }

    public RideOfferDTO getCurrentOfferForDriver(User fahrer) {
        RideOffer offer = offerRepository.findByFahrerRQAndStatus(fahrer, OfferStatus.PENDING)
                .orElseThrow(() -> new IllegalStateException("Kein aktuelles Angebot gefunden"));
        return toDTO(offer);
    }


    public List<RideOfferDTO> getCurrentOffersByRideRequest(Long rideRequestId) {
        List<RideOffer> offers = offerRepository.findByRideRequestId(rideRequestId);
        return offers.stream()
                .filter(offer -> offer.getStatus() == OfferStatus.PENDING)
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

}
