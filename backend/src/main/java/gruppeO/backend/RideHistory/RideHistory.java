package gruppeO.backend.RideHistory;


import gruppeO.backend.benutzerverwaltung.User;
import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
public class RideHistory {
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Id
    private long id;
    //MARKUS STRING

   // @JdbcTypeCode(SqlTypes.JSON)
   // private RouteInfo routeInfo;
    //private LocalDateTime startTime;
    private LocalDateTime endTime;
    private double distance;
    private double duration;
    private BigDecimal price;
    private int bewertungFahrer=0;
    private int bewertungKunde=0;
    private String benutzernameKunde;
    private String firstnameKunde;
    private String lastNameKunde;
    private String benutzernameFahrer;
    private String firstNameFahrer;
    private String lastNameFahrer;



   @ManyToOne
   private User kunde;
   @ManyToOne
   private User fahrer;

   public RideHistory() {}

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public LocalDateTime getEndTime() {
        return endTime;
    }

    public void setEndTime(LocalDateTime endTime) {
        this.endTime = endTime;
    }

    public double getDistance() {
        return distance;
    }

    public void setDistance(double distance) {
        this.distance = distance;
    }

    public double getDuration() {
        return duration;
    }

    public void setDuration(double duration) {
        this.duration = duration;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    public int getBewertungFahrer() {
        return bewertungFahrer;
    }

    public void setBewertungFahrer(int bewertungFahrer) {
        this.bewertungFahrer = bewertungFahrer;
    }

    public int getBewertungKunde() {
        return bewertungKunde;
    }

    public void setBewertungKunde(int bewertungKunde) {
        this.bewertungKunde = bewertungKunde;
    }

    public String getBenutzernameKunde() {
        return benutzernameKunde;
    }

    public void setBenutzernameKunde(String benutzernameKunde) {
        this.benutzernameKunde = benutzernameKunde;
    }

    public String getFirstnameKunde() {
        return firstnameKunde;
    }

    public void setFirstnameKunde(String firstnameKunde) {
        this.firstnameKunde = firstnameKunde;
    }

    public String getLastNameKunde() {
        return lastNameKunde;
    }

    public void setLastNameKunde(String lastNameKunde) {
        this.lastNameKunde = lastNameKunde;
    }

    public String getBenutzernameFahrer() {
        return benutzernameFahrer;
    }

    public void setBenutzernameFahrer(String benutzernameFahrer) {
        this.benutzernameFahrer = benutzernameFahrer;
    }

    public String getFirstNameFahrer() {
        return firstNameFahrer;
    }

    public void setFirstNameFahrer(String firstNameFahrer) {
        this.firstNameFahrer = firstNameFahrer;
    }

    public String getLastNameFahrer() {
        return lastNameFahrer;
    }

    public void setLastNameFahrer(String lastNameFahrer) {
        this.lastNameFahrer = lastNameFahrer;
    }




    public User getKunde() {
        return kunde;
    }

    public void setKunde(User kunde) {
        this.kunde = kunde;
    }

    public User getFahrer() {
        return fahrer;
    }

    public void setFahrer(User fahrer) {
        this.fahrer = fahrer;
    }
/*
    public RouteInfo getRouteInfo() {
        return routeInfo;
    }

    public void setRouteInfo(RouteInfo routeInfo) {
        this.routeInfo = routeInfo;
    }*/
}
