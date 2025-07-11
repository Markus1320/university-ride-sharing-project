package gruppeO.backend.Statistic;

import java.math.BigDecimal;

public class DailyStatisticDTO {

    private final int day;
    private final BigDecimal totalEarnings;
    private final double totalDistance;
    private final double totalDuration;
    private final double avgRating;

    public DailyStatisticDTO(int day, BigDecimal totalEarnings, double totalDistance, double totalDuration, double avgRating) {
        this.day = day;
        this.totalEarnings = totalEarnings;
        this.totalDistance = totalDistance;
        this.totalDuration = totalDuration;
        this.avgRating = avgRating;
    }

    public int getDay() { return day; }
    public BigDecimal getTotalEarnings() { return totalEarnings; }
    public double getTotalDistance() { return totalDistance; }
    public double getTotalDuration() { return totalDuration; }
    public double getAvgRating() { return avgRating; }
}
