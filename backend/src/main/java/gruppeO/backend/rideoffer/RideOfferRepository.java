package gruppeO.backend.rideoffer;

import gruppeO.backend.RideRequest.RideRequest;
import gruppeO.backend.benutzerverwaltung.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface RideOfferRepository extends JpaRepository<RideOffer, Long> {
    List<RideOffer> findByRideRequestId(Long rideRequestId);
    Optional<RideOffer> findByFahrerRQAndRideRequest(User fahrerRQ, RideRequest rideRequest);
    Optional<RideOffer> findByFahrerRQAndStatus(User fahrerRQ, OfferStatus status);

}