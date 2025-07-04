package gruppeO.backend.Statistic;

import java.math.BigDecimal;

public class DailyStatisticDTO {

    private final Integer day;
    private final BigDecimal totalEarnings;
    private final Double totalDistance;
    private final Double totalDuration;
    private final Double avgRating;

    public DailyStatisticDTO(Integer day, BigDecimal totalEarnings, Double totalDistance, Double totalDuration, Double avgRating) {
        this.day = day;
        this.totalEarnings = totalEarnings;
        this.totalDistance = totalDistance;
        this.totalDuration = totalDuration;
        this.avgRating = avgRating;
    }

    public Integer getDay() { return day; }
    public BigDecimal getTotalEarnings() { return totalEarnings; }
    public Double getTotalDistance() { return totalDistance; }
    public Double getTotalDuration() { return totalDuration; }
    public Double getAvgRating() { return avgRating; }
}
