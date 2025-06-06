package gruppeO.backend.rideoffer;

import gruppeO.backend.RideRequest.RideRequest;
import gruppeO.backend.RideRequest.RideRequestRepository;
import gruppeO.backend.benutzerverwaltung.User;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class RideOfferService {
    private final RideOfferRepository offerRepository;
    private final RideRequestRepository rideRequestRepository;

    public RideOfferService(RideOfferRepository offerRepository, RideRequestRepository rideRequestRepository) {
        this.offerRepository = offerRepository;
        this.rideRequestRepository = rideRequestRepository;
    }

    // Angebot erstellen
    public RideOffer createOffer(User driver, RideRequest rideRequest) {
        // Prüfen, ob schon ein aktives Angebot von diesem Fahrer existiert:
        Optional<RideOffer> existingOffer = offerRepository.findByDriverAndRideRequest(driver, rideRequest);
        if (existingOffer.isPresent()) {
            throw new IllegalStateException("Es existiert bereits ein Angebot für diese Fahranfrage von dir.");
        }
        RideOffer offer = new RideOffer(driver, rideRequest, OfferStatus.PENDING);
        return offerRepository.save(offer);
    }

    // Angebote zu einer Fahranfrage listen
    public List<RideOffer> getOffersByRideRequest(Long rideRequestId) {
        return offerRepository.findByRideRequestId(rideRequestId);
    }

    // Angebot annehmen (Kunde nimmt Angebot eines Fahrers an)
    public RideOffer acceptOffer(Long offerId, User customer) {
        RideOffer offer = offerRepository.findById(offerId)
                .orElseThrow(() -> new IllegalArgumentException("Angebot nicht gefunden"));

        if (!offer.getRideRequest().getKundeRQ().equals(customer)) {
            throw new IllegalStateException("Du darfst dieses Angebot nicht annehmen.");
        }

        // Alle anderen Angebote für diese Fahranfrage ablehnen
        List<RideOffer> offers = offerRepository.findByRideRequestId(offer.getRideRequest().getId());
        for (RideOffer o : offers) {
            if (!o.getId().equals(offerId)) {
                o.setStatus(OfferStatus.REJECTED);
                offerRepository.save(o);
            }
        }
        offer.setStatus(OfferStatus.ACCEPTED);
        return offerRepository.save(offer);
    }

    // Angebot ablehnen
    public RideOffer rejectOffer(Long offerId, User customer) {
        RideOffer offer = offerRepository.findById(offerId)
                .orElseThrow(() -> new IllegalArgumentException("Angebot nicht gefunden"));

        if (!offer.getRideRequest().getKundeRQ().equals(customer)) {
            throw new IllegalStateException("Du darfst dieses Angebot nicht ablehnen.");
        }

        offer.setStatus(OfferStatus.REJECTED);
        return offerRepository.save(offer);
    }

    // Angebot zurückziehen (vom Fahrer)
    public void withdrawOffer(Long offerId, User driver) {
        RideOffer offer = offerRepository.findById(offerId)
                .orElseThrow(() -> new IllegalArgumentException("Angebot nicht gefunden"));

        if (!offer.getDriver().equals(driver)) {
            throw new IllegalStateException("Du kannst nur deine eigenen Angebote zurückziehen.");
        }

        offerRepository.delete(offer);
    }

    // Status eines Angebots abfragen
    public OfferStatus getOfferStatus(Long offerId) {
        return offerRepository.findById(offerId)
                .map(RideOffer::getStatus)
                .orElse(null);
    }
}