package gruppeO.backend.benutzerverwaltung;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface BewertungRepository extends JpaRepository<Bewertung, Long> {
    List<Bewertung> findAllBykunde_Id(long id);
    List<Bewertung> findAllByfahrer_Id(long id);
}
