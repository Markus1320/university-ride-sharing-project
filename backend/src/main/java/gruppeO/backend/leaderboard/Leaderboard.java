package gruppeO.backend.leaderboard;

import gruppeO.backend.benutzerverwaltung.User;
import jakarta.persistence.*;

@Entity
public class Leaderboard {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne
    private User user;

    private double totalDistance;
    private double averageRating;
    private long totalDriveTime;
    private int totalRides;
    private double totalEarnings;

    public Leaderboard() {}

    public Leaderboard(User user, double totalDistance, double averageRating, long totalDriveTime, int totalRides, double totalEarnings) {
        this.user = user;
        this.totalDistance = totalDistance;
        this.averageRating = averageRating;
        this.totalDriveTime = totalDriveTime;
        this.totalRides = totalRides;
        this.totalEarnings = totalEarnings;
    }

    public Long getId() {
        return id;
    }

    public User getUser() {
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

    public double getTotalEarnings() {
        return totalEarnings;
    }

    public void setTotalDistance(double totalDistance) {
        this.totalDistance = totalDistance;
    }

    public void setAverageRating(double averageRating) {
        this.averageRating = averageRating;
    }

    public void setTotalDriveTime(long totalDriveTime) {
        this.totalDriveTime = totalDriveTime;
    }

    public void setTotalRides(int totalRides) {
        this.totalRides = totalRides;
    }

    public void setTotalEarnings(double totalEarnings) {
        this.totalEarnings = totalEarnings;
    }
}