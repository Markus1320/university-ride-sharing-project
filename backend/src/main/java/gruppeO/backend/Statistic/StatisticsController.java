package gruppeO.backend.Statistic;

import gruppeO.backend.benutzerverwaltung.User;
import gruppeO.backend.benutzerverwaltung.UserRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/statistics")
public class StatisticsController {

    private final StatisticsService statisticsService;
    private final UserRepository userRepository;


    public StatisticsController(StatisticsService statisticsService, UserRepository userRepository) {
        this.statisticsService = statisticsService;
        this.userRepository = userRepository;
    }

    @GetMapping("/monthly")
    public ResponseEntity<?> getMonthlyStatistics(Principal principal, @RequestParam int year) {
        try {
            if (principal == null) {
                return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Nicht authentifiziert");
            }

            String userName = principal.getName();
            User driver = userRepository.findByUsername(userName).
                    orElseThrow(() -> new UsernameNotFoundException("User not found"));

            if (year < 2000 || year > LocalDateTime.now().getYear()) {
                throw new IllegalArgumentException("Ungültiges Jahr");
            }

            List<MonthlyStatisticDTO> statistics = statisticsService.getMonthlyStatistics(year);

            return ResponseEntity.ok(statistics);

        } catch (UsernameNotFoundException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Benutzer nicht gefunden");
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Ein unerwarteter Fehler ist aufgetreten");
        }

    }

    @GetMapping("/daily")
    public ResponseEntity<?> getDailyStatistics(Principal principal, @RequestParam int month, @RequestParam int year) {
        try {

            if (principal == null) {
                return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Nicht authentifiziert");
            }
            String username = principal.getName();
            User driver = userRepository.findByUsername(username).
                    orElseThrow(() -> new UsernameNotFoundException("User not found"));

            if (month < 1 || month > 12) {
                throw new IllegalArgumentException("Ungültiger Monat");
            }
            if (year < 2000 || year > LocalDateTime.now().getYear()) {
                throw new IllegalArgumentException("Ungültiges Jahr");
            }

            List<DailyStatisticDTO> statistics = statisticsService.getDailyStatistics(month, year);

            return ResponseEntity.ok(statistics);

        } catch (UsernameNotFoundException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Benutzer nicht gefunden");
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Ein unerwarteter Fehler ist aufgetreten");
        }

    }
}
