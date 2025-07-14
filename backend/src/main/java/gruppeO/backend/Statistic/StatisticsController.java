package gruppeO.backend.Statistic;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/statistics")
public class StatisticsController {

    private final StatisticsService statisticsService;


    public StatisticsController(StatisticsService statisticsService) {
        this.statisticsService = statisticsService;
    }

    @GetMapping("/monthly")
    public ResponseEntity<?> getMonthlyStatistics(Principal principal, @RequestParam int year) {
        try {
            if (principal == null) {
                return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Nicht authentifiziert");
            }

            if (year < 2000 || year > LocalDateTime.now().getYear()) {
                throw new IllegalArgumentException("Ungültiges Jahr");
            }

            String username = principal.getName();

            List<MonthlyStatisticDTO> statistics = statisticsService.getMonthlyStatistics(username, year);

            return ResponseEntity.ok(statistics);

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

            if (month < 1 || month > 12) {
                throw new IllegalArgumentException("Ungültiger Monat");
            }
            if (year < 2000 || year > LocalDateTime.now().getYear()) {
                throw new IllegalArgumentException("Ungültiges Jahr");
            }

            String username = principal.getName();

            List<DailyStatisticDTO> statistics = statisticsService.getDailyStatistics(username, month, year);

            return ResponseEntity.ok(statistics);

        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Ein unerwarteter Fehler ist aufgetreten");
        }

    }
}
