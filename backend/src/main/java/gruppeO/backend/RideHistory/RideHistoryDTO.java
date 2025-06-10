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
//private String firstnameKunde;
//private String lastnameKunde;
private String kundeName;
private String fahrerName;
private String benutzernameKunde;
private String benutzerNameFahrer;
//private String firstnameFahrer;
//private String lastnameFahrer;
//private String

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
/*
    public String getFirstnameKunde() {
        return firstnameKunde;
    }

    public void setFirstnameKunde(String firstnameKunde) {
        this.firstnameKunde = firstnameKunde;
    }

    public String getLastnameKunde() {
        return lastnameKunde;
    }

    public void setLastnameKunde(String lastnameKunde) {
        this.lastnameKunde = lastnameKunde;
    }
*/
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
/*
    public String getFirstnameFahrer() {
        return firstnameFahrer;
    }

    public void setFirstnameFahrer(String firstnameFahrer) {
        this.firstnameFahrer = firstnameFahrer;
    }

    public String getLastnameFahrer() {
        return lastnameFahrer;
    }

    public void setLastnameFahrer(String lastnameFahrer) {
        this.lastnameFahrer = lastnameFahrer;
    }*/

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
