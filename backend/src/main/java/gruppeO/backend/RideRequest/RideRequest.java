package gruppeO.backend.RideRequest;

import gruppeO.backend.benutzerverwaltung.User;
import gruppeO.backend.benutzerverwaltung.userprofile.CarClass;
import jakarta.persistence.*;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import java.time.LocalDateTime;


@Entity
public class RideRequest {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private long id;

    //Start
    private double startLat;
    private double startLng;

    //ziel
    private double endLat;
    private double endLng;

    private double price;

    //Autoklasse
    @Enumerated(EnumType.STRING)
    private CarClass carClass;
    @Enumerated(EnumType.STRING)
    private RideRequestStatus status;

    //aktiv
    private boolean active;

    @OneToOne
    private User KundeRQ;
    @OneToOne
    private User FahrerRQ;

    private LocalDateTime createdDateTime;
    private double distance;
    private int customerRating;
    private int driverRating;

  //RouteInfo

    //kostruktor
    //Default
    public RideRequest() {}

    public RideRequest(double startLat, double startLng, double endLat, double endLng,CarClass carClass, boolean active, User KundeRQ) {
    this.startLat = startLat;
    this.startLng = startLng;
    this.endLat = endLat;
    this.endLng = endLng;
    this.carClass = carClass;
    this.active = active;
    this.KundeRQ = KundeRQ;
    }

    public RideRequest(double startLat, double startLng, double endLat, double endLng,CarClass carClass, User KundeRQ, LocalDateTime createdDateTime, double distance, int customerRating) {
        this.startLat = startLat;
        this.startLng = startLng;
        this.endLat = endLat;
        this.endLng = endLng;
        this.carClass = carClass;
        this.KundeRQ = KundeRQ;
        this.createdDateTime = createdDateTime;
        this.distance = distance;
        this.customerRating = customerRating;
        this.driverRating = driverRating;
    }

    //Getter und Setter


    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public double getStartLat() {
        return startLat;
    }

    public void setStartLat(double startLat) {
        this.startLat = startLat;
    }

    public double getStartLng() {
        return startLng;
    }

    public void setStartLng(double startLng) {
        this.startLng = startLng;
    }

    public double getEndLat() {
        return endLat;
    }

    public void setEndLat(double endLat) {
        this.endLat = endLat;
    }

    public double getEndLng() {
        return endLng;
    }

    public void setEndLng(double endLng) {
        this.endLng = endLng;
    }

    public CarClass getCarClass() {
        return carClass;
    }

    public void setCarClass(CarClass carClass) {
        this.carClass = carClass;
    }

    public RideRequestStatus getStatus() {
        return status;
    }

    public void setStatus(RideRequestStatus status) {
        this.status = status;
    }

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }


@JdbcTypeCode(SqlTypes.JSON)

  private  RouteInfo routeInfo;

    public RouteInfo getRouteInfo() {

        return routeInfo;
    }

    public void setRouteInfo(RouteInfo routeInfo) {
        this.routeInfo = routeInfo;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public User getKundeRQ() {
        return KundeRQ;
    }

    public void setKundeRQ(User kundeRQ) {
        KundeRQ = kundeRQ;
    }

    public User getFahrerRQ() {
        return FahrerRQ;
    }

    public void setFahrerRQ(User fahrerRQ) {
        FahrerRQ = fahrerRQ;
    }

    public LocalDateTime getCreatedDateTime() {
        return createdDateTime;
    }

    public void setCreatedDateTime(LocalDateTime createdDateTime) {
        this.createdDateTime = createdDateTime;
    }

    public double getDistance() {
        return distance;
    }

    public void setDistance(double distance) {
        this.distance = distance;
    }

    public int getCustomerRating() {
        return customerRating;
    }

    public void setCustomerRating(int customerRating) {
        this.customerRating = customerRating;
    }

    public int getDriverRating() {
        return driverRating;
    }

    public void setDriverRating(int driverRating) {
        this.driverRating = driverRating;
    }
}

