package gruppeO.backend.rideoffer;

import gruppeO.backend.Chat.ChatRoomService;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import gruppeO.backend.RideRequest.RideRequestRepository;
import gruppeO.backend.benutzerverwaltung.UserService;
import gruppeO.backend.RideRequest.RideRequestStatus;
import gruppeO.backend.benutzerverwaltung.UserDTO;
import gruppeO.backend.benutzerverwaltung.User;
import gruppeO.backend.RideRequest.RideRequest;
import org.springframework.stereotype.Service;
import java.util.Optional;
import java.util.List;


@Service
public class RideOfferService {
    private final RideOfferRepository offerRepository;
    private final RideRequestRepository rideRequestRepository;
    private final UserService userService;
    private final SimpMessagingTemplate simpMessagingTemplate;
    private final ChatRoomService chatRoomService;

    public RideOfferService(RideOfferRepository offerRepository, RideRequestRepository rideRequestRepository, UserService userService, SimpMessagingTemplate simpMessagingTemplate,ChatRoomService chatRoomService) {
        this.offerRepository = offerRepository;
        this.rideRequestRepository = rideRequestRepository;
        this.userService = userService;
        this.simpMessagingTemplate = simpMessagingTemplate;
        this.chatRoomService = chatRoomService;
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
        //Chat erstellen
        this.chatRoomService.createChatRoom(offer);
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
            
        User fahrer = offer.getFahrerRQ();
        simpMessagingTemplate.convertAndSendToUser(fahrer.getUsername(), "/topic/notifications", "RIDE-OFFER-REJECTED");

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
}
