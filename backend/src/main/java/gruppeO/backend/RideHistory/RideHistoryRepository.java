package gruppeO.backend.RideHistory;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Repository

public interface RideHistoryRepository extends JpaRepository<RideHistory, Long> {
    List<RideHistory> findAllByKunde_Id(long id);
    List<RideHistory> findAllByFahrer_Id(long id);
    Optional <RideHistory>findByRideRequestid(long id);
    List<RideHistory> findByBenutzernameFahrerAndEndTimeBetween(String username, LocalDateTime start, LocalDateTime end);

}
