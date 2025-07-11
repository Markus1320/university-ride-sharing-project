package gruppeO.backend.Statistic;

import java.math.BigDecimal;

public class MonthlyStatisticDTO {

    private final int month;
    private final BigDecimal totalEarnings;
    private final double totalDistance;
    private final double totalDuration;
    private final double avgRating;

    public MonthlyStatisticDTO(int month, BigDecimal totalEarnings, double totalDistance, double totalDuration, double avgRating) {
        this.month = month;
        this.totalEarnings = totalEarnings;
        this.totalDistance = totalDistance;
        this.totalDuration = totalDuration;
        this.avgRating = avgRating;
    }

    public int getMonth() { return month; }
    public BigDecimal getTotalEarnings() { return totalEarnings; }
    public double getTotalDistance() { return totalDistance; }
    public double getTotalDuration() { return totalDuration; }
    public double getAvgRating() { return avgRating; }
}
