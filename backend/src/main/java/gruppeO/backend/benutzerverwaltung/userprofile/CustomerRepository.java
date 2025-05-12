package gruppeO.backend.benutzerverwaltung.userprofile;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

//Repository Klasse (Persistence Layer)
@Repository
public interface CustomerRepository extends JpaRepository<Customer, Long> {

    //Sucht einen eindeutigen Usernamen, höchstens ein Treffer
    @Query("SELECT c FROM Customer c WHERE c.username = :username")
    Optional<Customer> findByUsername(@Param("username") String username);

    //Sucht alle mit dem Username, mehrere Treffer möglich
    @Query("SELECT c FROM Customer c WHERE c.username = :username")
    List<Customer> findAllByUsername(@Param("username") String username);


}




