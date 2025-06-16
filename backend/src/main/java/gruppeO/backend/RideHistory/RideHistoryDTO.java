package gruppeO.backend.RideHistory;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class RideHistoryDTO {
private long id;
private LocalDateTime endtime;
private double distance;
private double duration;
private BigDecimal price;
private int bewertungFahrer;
private int bewertungKunde;
private String kundeName;
private String fahrerName;
private String benutzernameKunde;
private String benutzerNameFahrer;


public RideHistoryDTO() {}

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public LocalDateTime getEndtime() {
        return endtime;
    }

    public void setEndtime(LocalDateTime endtime) {
        this.endtime = endtime;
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

    public String getBenutzerNameFahrer() {
        return benutzerNameFahrer;
    }

    public void setBenutzerNameFahrer(String benutzerNameFahrer) {
        this.benutzerNameFahrer = benutzerNameFahrer;
    }

    public String getKundeName() {
        return kundeName;
    }

    public void setKundeName(String kundeName) {
        this.kundeName = kundeName;
    }

    public String getFahrerName() {
        return fahrerName;
    }

    public void setFahrerName(String fahrerName) {
        this.fahrerName = fahrerName;
    }
}
