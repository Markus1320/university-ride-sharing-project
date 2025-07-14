package gruppeO.backend;

import gruppeO.backend.RideHistory.RideHistory;
import gruppeO.backend.RideHistory.RideHistoryRepository;
import gruppeO.backend.Statistic.DailyStatisticDTO;
import gruppeO.backend.Statistic.MonthlyStatisticDTO;
import gruppeO.backend.Statistic.StatisticsService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class StatisticsServiceTest {

    @Mock
    private RideHistoryRepository rideHistoryRepository;

    @InjectMocks
    private StatisticsService statisticsService;

    @Test
    void shouldCalculateMonthlyStatisticsCorrectly() {
        String username = "Anna";

        // Zwei Fahrten im Januar
        RideHistory ride1 = new RideHistory();
        ride1.setEndTime(LocalDateTime.of(2025, 1, 10, 14, 0));
        ride1.setPrice(BigDecimal.valueOf(10));
        ride1.setDistance(5.0);
        ride1.setDuration(20);
        ride1.setBewertungFahrer(5);

        RideHistory ride2 = new RideHistory();
        ride2.setEndTime(LocalDateTime.of(2025, 1, 25, 17, 0));
        ride2.setPrice(BigDecimal.valueOf(15));
        ride2.setDistance(3.0);
        ride2.setDuration(10);
        ride2.setBewertungFahrer(4);

        when(rideHistoryRepository.findByBenutzernameFahrerAndEndTimeBetween(
                username,
                LocalDateTime.of(2025, 1, 1, 0, 0),
                LocalDateTime.of(2026, 1, 1, 0, 0)
        )).thenReturn(List.of(ride1, ride2));

        List<MonthlyStatisticDTO> result = statisticsService.getMonthlyStatistics(username, 2025);

        assertEquals(1, result.size());

        MonthlyStatisticDTO dto = result.get(0);
        assertEquals(1, dto.getMonth()); // Januar
        assertEquals(BigDecimal.valueOf(25), dto.getTotalEarnings());
        assertEquals(8.0, dto.getTotalDistance(), 0.01);
        assertEquals(30.0, dto.getTotalDuration(), 0.01);
        assertEquals(4.5, dto.getAvgRating(), 0.01);
    }
}
