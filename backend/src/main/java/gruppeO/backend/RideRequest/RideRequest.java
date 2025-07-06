package gruppeO.backend.RideRequest;

import gruppeO.backend.benutzerverwaltung.User;
import gruppeO.backend.benutzerverwaltung.userprofile.CarClass;
import gruppeO.backend.rideoffer.RideOffer;
import jakarta.persistence.*;


import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;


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

    //Zwischenstopps (snapped waypoints)
    @JdbcTypeCode(SqlTypes.JSON)
    private double[][] stops;

    //Indices der snapped to waypoints in den routeCoords
    @JdbcTypeCode(SqlTypes.JSON)
    private int[] waypoint_indices;

    private BigDecimal price;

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

    @OneToMany(mappedBy = "rideRequest", cascade = CascadeType.REMOVE, orphanRemoval = true)
    private List<RideOffer> rideOffers = new ArrayList<>();

    private LocalDateTime createdDateTime;
    private double distance;
    private int customerRating;
    private int driverRating;

  //RouteInfo
    private double distanceRQ;
    private double durationRQ;
    
    @JdbcTypeCode(SqlTypes.JSON)
    private double[][] routeCoords;
    @Lob
    private String routeGeoJson;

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

    public void updateFromRouteInfo(RouteInfo newRouteInfo, BigDecimal newPrice) {
        this.routeGeoJson = newRouteInfo.getRouteGeoJson();
        this.routeCoords = newRouteInfo.getRouteCoords();
        this.distanceRQ = newRouteInfo.getDistance();
        this.durationRQ = newRouteInfo.getDuration();
        this.waypoint_indices = newRouteInfo.getWaypoint_indices();
        this.stops = newRouteInfo.getStops();

        this.startLat = this.routeCoords[0][1];
        this.startLng = this.routeCoords[0][0];
        this.endLat = this.routeCoords[this.routeCoords.length - 1][1];
        this.endLng = this.routeCoords[this.routeCoords.length - 1][0];

        this.price = newPrice;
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

    public double[][] getStops() {
        return stops;
    }

    public void setStops(double[][] stops) {
        this.stops = stops;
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

/*
@JdbcTypeCode(SqlTypes.JSON)

  private  RouteInfo routeInfo;

    public RouteInfo getRouteInfo() {

        return routeInfo;
    }

    public void setRouteInfo(RouteInfo routeInfo) {
        this.routeInfo = routeInfo;
    }
*/
    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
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

    public double getDistanceRQ() {
        return distanceRQ;
    }

    public void setDistanceRQ(double distanceRQ) {
        this.distanceRQ = distanceRQ;
    }

    public double getDurationRQ() {
        return durationRQ;
    }

    public void setDurationRQ(double durationRQ) {
        this.durationRQ = durationRQ;
    }
    
    public double[][] getRouteCoords() {
        return routeCoords;
    }

    public void setRouteCoords(double[][] routeCoords) {
        this.routeCoords = routeCoords;
    }

    public String getRouteGeoJson() {
        return routeGeoJson;
    }

    public void setRouteGeoJson(String routeGeoJson) {
        this.routeGeoJson = routeGeoJson;
    }

    public int[] getWaypoint_indices() {
        return waypoint_indices;
    }

    public void setWaypoint_indices(int[] waypoint_indices) {
        this.waypoint_indices = waypoint_indices;
    }
}

