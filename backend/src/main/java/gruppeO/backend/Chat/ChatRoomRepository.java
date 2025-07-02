package gruppeO.backend.Chat;

import gruppeO.backend.RideHistory.RideHistory;
import gruppeO.backend.rideoffer.RideOffer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ChatRoomRepository extends JpaRepository<ChatRoom, Long> {
    //Optional<ChatRoom> findByRideOffer(RideOffer rideOffer);
    Optional<ChatRoom> findById(long id);
    List<ChatRoom> findAllByKunde_Id(long id);
    List<ChatRoom> findAllByFahrer_Id(long id);
    @Query("SELECT c FROM ChatRoom c where c.fahrer.id = :fahrerId AND c.kunde.id = :kundeId")
    Optional<ChatRoom>findByIds(@Param("fahrerId") long fahrerId, @Param("kundeId") long kundeId);
}
