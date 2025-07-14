package gruppeO.backend.leaderboard;

import gruppeO.backend.benutzerverwaltung.UserDTO;

import java.math.BigDecimal;

public class LeaderboardDTO {

    private UserDTO user;
    private double totalDistance;
    private double averageRating;
    private long totalDriveTime;
    private int totalRides;
    private BigDecimal totalEarnings;


    public LeaderboardDTO(UserDTO user, double totalDistance, double averageRating, long totalDriveTime, int totalRides, BigDecimal totalEarnings) {
        this.user = user;
        this.totalDistance = totalDistance;
        this.averageRating = averageRating;
        this.totalDriveTime = totalDriveTime;
        this.totalRides = totalRides;
        this.totalEarnings = totalEarnings;
    }

    public UserDTO getUser() {
        return user;
    }

    public double getTotalDistance() {
        return totalDistance;
    }

    public double getAverageRating() {
        return averageRating;
    }

    public long getTotalDriveTime() {
        return totalDriveTime;
    }

    public int getTotalRides() {
        return totalRides;
    }

    public BigDecimal getTotalEarnings() {
        return totalEarnings;
    }
}
