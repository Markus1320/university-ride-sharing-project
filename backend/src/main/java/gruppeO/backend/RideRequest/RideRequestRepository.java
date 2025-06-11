package gruppeO.backend.RideRequest;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface RideRequestRepository extends JpaRepository<RideRequest, Long> {
   @Query("SELECT r FROM RideRequest r where r.KundeRQ.id = :userId AND r.active=true")
   Optional<RideRequest> findByUserAndActive(@Param("userId")long userId);
   @Query("SELECT r FROM RideRequest r where r.FahrerRQ.id = :userId AND r.active=true")
   Optional<RideRequest> findByUserAndActiveDriver(@Param("userId")long userId);
   @Query("SELECT r FROM RideRequest r where r.KundeRQ.id = :userId")
   Optional<RideRequest> findByUserId(@Param("userId") long userId);
   List<RideRequest> findAll();

}
