package gruppeO.backend.Statistic;

import gruppeO.backend.RideHistory.RideHistory;
import gruppeO.backend.RideHistory.RideHistoryRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class StatisticsService {

    private final RideHistoryRepository rideHistoryRepository;

    public StatisticsService(RideHistoryRepository rideHistoryRepository) {
        this.rideHistoryRepository = rideHistoryRepository;
    }


    public List<MonthlyStatisticDTO> getMonthlyStatistics(String username, int year) {

        LocalDateTime start = LocalDateTime.of(year, 1, 1, 0, 0);
        LocalDateTime end = LocalDateTime.of(year + 1, 1, 1, 0, 0);

        List<RideHistory> rides = rideHistoryRepository.findByBenutzernameFahrerAndEndTimeBetween(username, start, end);

        // Gruppierung nach Monat
        Map<Integer, List<RideHistory>> grouped = rides.stream()
                .collect(Collectors.groupingBy(ride -> ride.getEndTime().getMonthValue()));

        // Ergebnisliste
        List<MonthlyStatisticDTO> statistics = new ArrayList<>();

        // Monate sortieren
        List<Integer> sortedMonths = new ArrayList<>(grouped.keySet());
        Collections.sort(sortedMonths);

        for (Integer month : sortedMonths) {
            List<RideHistory> list = grouped.get(month);

            BigDecimal totalEarnings = BigDecimal.ZERO;
            double totalDistance = 0;
            double totalDuration = 0;
            double totalRating = 0;
            int ratingCount = 0;

            for (RideHistory ride : list) {
                if (ride.getPrice() != null) {
                    totalEarnings = totalEarnings.add(ride.getPrice());
                }
                totalDistance += ride.getDistance();
                totalDuration += ride.getDuration();
                totalRating += ride.getBewertungFahrer();
                ratingCount++;
            }

            double avgRating = ratingCount > 0 ? totalRating / ratingCount : 0;

            MonthlyStatisticDTO dto = new MonthlyStatisticDTO(month, totalEarnings, totalDistance,
                    totalDuration, avgRating);

            statistics.add(dto);
        }
        return statistics;

    }


    public List<DailyStatisticDTO> getDailyStatistics(String username, int month, int year) {
        LocalDateTime start = LocalDateTime.of(year, month, 1, 0, 0);
        LocalDateTime end = start.plusMonths(1); // nächster Monat

        List<RideHistory> rides = rideHistoryRepository.findByBenutzernameFahrerAndEndTimeBetween(username, start, end);

        // Gruppierung nach Tagen
        Map<Integer, List<RideHistory>> grouped = rides.stream()
                .collect(Collectors.groupingBy(ride -> ride.getEndTime().getDayOfMonth()));

        // Ergebnisliste vorbereiten
        List<DailyStatisticDTO> statistics = new ArrayList<>();

        // Tage sortieren
        List<Integer> sortedDays = new ArrayList<>(grouped.keySet());
        Collections.sort(sortedDays);

        for (Integer day : sortedDays) {
            List<RideHistory> list = grouped.get(day);

            BigDecimal totalEarnings = BigDecimal.ZERO;
            double totalDistance = 0;
            double totalDuration = 0;
            double totalRating = 0;
            int ratingCount = 0;

            for (RideHistory ride : list) {
                if (ride.getPrice() != null) {
                    totalEarnings = totalEarnings.add(ride.getPrice());
                }
                totalDistance += ride.getDistance();
                totalDuration += ride.getDuration();
                totalRating += ride.getBewertungFahrer();
                ratingCount++;
            }

            double avgRating = ratingCount > 0 ? totalRating / ratingCount : 0;

            DailyStatisticDTO dto = new DailyStatisticDTO(day, totalEarnings, totalDistance,
                    totalDuration, avgRating);

            statistics.add(dto);
        }
        return statistics;
    }

}
