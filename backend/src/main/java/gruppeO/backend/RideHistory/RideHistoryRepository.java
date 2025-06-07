package gruppeO.backend.RideHistory;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository

public interface RideHistoryRepository extends JpaRepository<RideHistory, Long> {
    List<RideHistory> findAllByKunde_Id(long id);
    List<RideHistory> findAllByFahrer_Id(long id);

}
