package gruppeO.backend.benutzerverwaltung;

import java.util.List;
import java.util.Optional;

import gruppeO.backend.benutzerverwaltung.userprofile.Driver;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByEmail(String email);

    Optional<User> findByUsername(String username);
    Optional<User> findById(long userid);

    List<User> findAllByEmail(String email);

}
