package gruppeO.backend.benutzerverwaltung;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import gruppeO.backend.benutzerverwaltung.userprofile.Driver;
import jakarta.transaction.Transactional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByEmail(String email);

    Optional<User> findByUsername(String username);
    Optional<User> findById(long userid);

    List<User> findAllByEmail(String email);

    @Modifying
    @Transactional
    @Query("UPDATE User u SET u.otpVerified = false WHERE u.lastVerificationDate < :yesterday")
    void unauthorizeAllAfter24h(@Param("yesterday") LocalDateTime yesterday);

}
