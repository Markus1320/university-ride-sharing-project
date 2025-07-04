package gruppeO.backend.Statistic;

import java.math.BigDecimal;

public class MonthlyStatisticDTO {

    private final Integer month;
    private final BigDecimal totalEarnings;
    private final Double totalDistance;
    private final Double totalDuration;
    private final Double avgRating;

    public MonthlyStatisticDTO(Integer month, BigDecimal totalEarnings, Double totalDistance, Double totalDuration, Double avgRating) {
        this.month = month;
        this.totalEarnings = totalEarnings;
        this.totalDistance = totalDistance;
        this.totalDuration = totalDuration;
        this.avgRating = avgRating;
    }

    public Integer getMonth() { return month; }
    public BigDecimal getTotalEarnings() { return totalEarnings; }
    public Double getTotalDistance() { return totalDistance; }
    public Double getTotalDuration() { return totalDuration; }
    public Double getAvgRating() { return avgRating; }
}
