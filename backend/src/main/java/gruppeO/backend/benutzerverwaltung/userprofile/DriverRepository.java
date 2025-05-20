package gruppeO.backend.benutzerverwaltung.userprofile;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

//Repository Klasse (Persistence Layer)
@Repository
public interface DriverRepository extends JpaRepository<Driver, Long> {

    //Sucht einen eindeutigen Usernamen, höchstens ein Treffer
    @Query("SELECT d FROM Driver d WHERE d.username = :username")
    Optional<Driver> findByUsername(@Param("username") String username);

    //Sucht alle mit dem Username, mehrere Treffer möglich
    @Query("SELECT d FROM Driver d WHERE d.username = :username")
    List<Driver> findAllByUsername(@Param("username") String username);

}
