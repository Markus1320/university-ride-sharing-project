package gruppeO.backend.RideRequest;

import gruppeO.backend.benutzerverwaltung.Bewertung;
import gruppeO.backend.benutzerverwaltung.UserDTO;
import gruppeO.backend.benutzerverwaltung.userprofile.CarClass;

import java.time.LocalDateTime;

public class RideRequestDTO {
    private double [] startDTO= new double[2];
    private double [] endDTO= new double[2];
    private double[][] stops;

    private boolean active;
    private CarClass carClassDTO;
    private UserDTO userDTO;
    private RideRequestStatus status;
    private double distanceDTO;
    private double durationDTO;
    private double priceDTO;

    private Long id;
    private LocalDateTime createdDateTimeDTO;
    private double customerRatingDTO;
    private double driverRatingDTO;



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

    public double[][] getStops() {
        return stops;
    }

    public void setStops(double[][] stops) {
        this.stops = stops;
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

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public LocalDateTime getCreatedDateTimeDTO() {
        return createdDateTimeDTO;
    }

    public void setCreatedDateTimeDTO(LocalDateTime createdDateTimeDTO) {
        this.createdDateTimeDTO = createdDateTimeDTO;
    }

    public double getCustomerRatingDTO() {
        return customerRatingDTO;
    }

    public void setCustomerRatingDTO(double customerRatingDTO) {
        this.customerRatingDTO = customerRatingDTO;
    }

    public double getDriverRatingDTO() {
        return driverRatingDTO;
    }

    public void setDriverRatingDTO(double driverRatingDTO) {
        this.driverRatingDTO = driverRatingDTO;
    }



    public RideRequestDTO() {
    }
    public RideRequestDTO(long id,double [] startDTO, double [] endDTO,boolean active, CarClass carClassDTO, UserDTO userDTO,RideRequestStatus status) {
        this.id=id;
        this.startDTO = startDTO;
        this.endDTO = endDTO;
        this.active = active;
        this.carClassDTO = carClassDTO;
        this.userDTO = userDTO;
        this.status = status;
    }

    public RideRequestDTO(Long id, LocalDateTime createdDateTimeDTO, UserDTO userDTO, int customerRatingDTO, CarClass carClassDTO, double [] startDTO, double [] endDTO) {
        this.id = id;
        this.createdDateTimeDTO = createdDateTimeDTO;
        this.userDTO = userDTO;
        this.customerRatingDTO = customerRatingDTO;
        this.carClassDTO = carClassDTO;
        this.startDTO = startDTO;
        this.endDTO = endDTO;
    }


}
