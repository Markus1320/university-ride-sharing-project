package gruppeO.backend.Chat;

import gruppeO.backend.rideoffer.RideOffer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ChatRoomRepository extends JpaRepository<ChatRoom, Long> {
    Optional<ChatRoom> findByRideOffer(RideOffer rideOffer);
    Optional<ChatRoom> findById(long id);
}
