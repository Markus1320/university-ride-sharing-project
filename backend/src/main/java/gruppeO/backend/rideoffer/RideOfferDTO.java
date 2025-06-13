package gruppeO.backend.rideoffer;

import gruppeO.backend.benutzerverwaltung.UserDTO;

public class RideOfferDTO {
    private Long offerId;
    private Long rideRequestId;
    private UserDTO driver;
    private boolean active;
    private OfferStatus status;

    public RideOfferDTO() {

    }

    public RideOfferDTO(Long offerId, Long rideRequestId, UserDTO driver, boolean active, OfferStatus status) {
        this.offerId = offerId;
        this.rideRequestId = rideRequestId;
        this.driver = driver;
        this.active = active;
        this.status = status;
    }


    public Long getOfferId() { return offerId; }
    public void setOfferId(Long offerId) { this.offerId = offerId; }

    public Long getRideRequestId() { return rideRequestId; }
    public void setRideRequestId(Long rideRequestId) { this.rideRequestId = rideRequestId; }

    public UserDTO getDriver() { return driver; }
    public void setDriver(UserDTO driver) { this.driver = driver; }

    public boolean isActive() { return active; }
    public void setActive(boolean active) { this.active = active; }

    public OfferStatus getStatus() { return status; }
    public void setStatus(OfferStatus status) { this.status = status; }
}