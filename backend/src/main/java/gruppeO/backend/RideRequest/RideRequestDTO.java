package gruppeO.backend.RideRequest;

import gruppeO.backend.benutzerverwaltung.User;
import gruppeO.backend.benutzerverwaltung.UserDTO;
import gruppeO.backend.benutzerverwaltung.userprofile.CarClass;

public class RideRequestDTO {
    private double [] startDTO= new double[2];
    private double [] endDTO= new double[2];
    private boolean active;
    private CarClass carClassDTO;
    private UserDTO userDTO;
    private RideRequestStatus status;
    private double distanceDTO;
    private double durationDTO;
    private double priceDTO;

    public double[] getStartDTO() {
        return startDTO;
    }

    public void setStartDTO(double[] startDTO) {
        this.startDTO = startDTO;
    }

    public double[] getEndDTO() {
        return endDTO;
    }

    public void setEndDTO(double[] endDTO) {
        this.endDTO = endDTO;
    }

    public CarClass getCarClassDTO() {
        return carClassDTO;
    }

    public void setCarClassDTO(CarClass carClassDTO) {
        this.carClassDTO = carClassDTO;
    }

   public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;

    }

    public UserDTO getUserDTO() {
        return userDTO;
    }

    public void setUserDTO(UserDTO userDTO) {
        this.userDTO = userDTO;
    }

    public RideRequestStatus getStatus() {
        return status;
    }

    public void setStatus(RideRequestStatus status) {
        this.status = status;
    }

    public double getDistanceDTO() {
        return distanceDTO;
    }

    public void setDistanceDTO(double distanceDTO) {
        this.distanceDTO = distanceDTO;
    }

    public double getDurationDTO() {
        return durationDTO;
    }

    public void setDurationDTO(double durationDTO) {
        this.durationDTO = durationDTO;
    }

    public double getPriceDTO() {
        return priceDTO;
    }

    public void setPriceDTO(double priceDTO) {
        this.priceDTO = priceDTO;
    }

    public RideRequestDTO() {
    }
    public RideRequestDTO(double [] startDTO, double [] endDTO,boolean active, CarClass carClassDTO, UserDTO userDTO,RideRequestStatus status) {
        this.startDTO = startDTO;
        this.endDTO = endDTO;
        this.active = active;
        this.carClassDTO = carClassDTO;
        this.userDTO = userDTO;
        this.status = status;
    }

}
