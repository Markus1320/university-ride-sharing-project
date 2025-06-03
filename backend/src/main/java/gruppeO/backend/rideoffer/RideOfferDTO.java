package gruppeO.backend.rideoffer;
public class RideOfferDTO {
    private Long offerId;
    private Long rideRequestId;
    private String driverUsername;
    private boolean active;

    // Default constructor
    public RideOfferDTO() {}

    public RideOfferDTO(Long offerId, Long rideRequestId, String driverUsername, boolean active) {
        this.offerId = offerId;
        this.rideRequestId = rideRequestId;
        this.driverUsername = driverUsername;
        this.active = active;
    }


    public Long getOfferId() { return offerId; }
    public void setOfferId(Long offerId) { this.offerId = offerId; }

    public Long getRideRequestId() { return rideRequestId; }
    public void setRideRequestId(Long rideRequestId) { this.rideRequestId = rideRequestId; }

    public String getDriverUsername() { return driverUsername; }
    public void setDriverUsername(String driverUsername) { this.driverUsername = driverUsername; }

    public boolean isActive() { return active; }
    public void setActive(boolean active) { this.active = active; }
}