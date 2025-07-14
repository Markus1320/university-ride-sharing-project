package gruppeO.backend.benutzerverwaltung;


import com.fasterxml.jackson.annotation.JsonManagedReference;
import gruppeO.backend.Account.Account;
import gruppeO.backend.benutzerverwaltung.userprofile.CarClass;
import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.LocalDate;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    private Long id;

    private String username;
    @Column(unique = true)
    private String email;
    private String password;
    // Für Zwei-Faktor-Authentifizierung
    private String otpCode;
    private LocalDateTime otpExpiry;
    private boolean otpVerified;
    private LocalDateTime lastVerificationDate;
    private String firstName;
    private String lastName;
    @Enumerated(EnumType.STRING)
    private Role role;
    private LocalDate birthDate;
    private double rating;
    private int totalRides;
    private CarClass carClass;
    private double totalRatings;
    private double distanceDriver;
    private long totalDriveTime;
    private BigDecimal totalEarnings = BigDecimal.ZERO;
    // Als Base64 encodiert
    @Lob
    private String profilePictureFile;

    //Geldkonto
    @OneToOne(mappedBy = "user", cascade = CascadeType.ALL)
    @JsonManagedReference
    private Account account;

    //Bewertung
    @OneToMany
    private List<Bewertung> bewertungen = new ArrayList<>();



    public User() {}

    public User(String username, String email, String password, String firstName, String lastName, LocalDate birthDate, Role role,String profilePictureFile, boolean otpVerified, LocalDateTime lastVerificationDate) {
        this.username = username;
        this.email = email;
        this.password = password;
        this.firstName = firstName;
        this.lastName = lastName;
        this.birthDate = birthDate;
        this.role = role;
        this.profilePictureFile = profilePictureFile;
        this.otpVerified = otpVerified;
        this.lastVerificationDate = lastVerificationDate;
    }

    public User(String username, String email, String firstName, String lastName, Role role, LocalDate birthDate, String profilePictureFile, double rating, int totalRides, double totalRatings, CarClass carClass, Account account) {
        this.username = username;
        this.email = email;
        this.firstName = firstName;
        this.lastName = lastName;
        this.role = role;
        this.birthDate = birthDate;
        this.profilePictureFile = profilePictureFile;
        this.rating = rating;
        this.totalRides = totalRides;
        this.totalRatings = totalRatings;
        this.carClass = carClass;
        this.account = account;
    }

    public BigDecimal getTotalEarnings() {
        return totalEarnings;
    }

    public void setTotalEarnings(BigDecimal totalEarnings) {
        this.totalEarnings = totalEarnings;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getOtpCode() {
        return otpCode;
    }

    public void setOtpCode(String otpCode) {
        this.otpCode = otpCode;
    }

    public LocalDateTime getOtpExpiry() {
        return otpExpiry;
    }

    public void setOtpExpiry(LocalDateTime otpExpiry) {
        this.otpExpiry = otpExpiry;
    }

    public boolean isOtpVerified() {
        return otpVerified;
    }

    public void setOtpVerified(boolean otpVerified) {
        this.otpVerified = otpVerified;
    }

    public String getFirstName() { return firstName; }

    public void setFirstName(String firstName) { this.firstName = firstName; }

    public String getLastName() { return lastName; }

    public void setLastName(String lastName) { this.lastName = lastName; }

    public Role getRole() { return role; }

    public void setRole(Role role) { this.role = role; }

    public LocalDate getBirthDate() { return birthDate; }

    public void setBirthDate(LocalDate birthDate) { this.birthDate = birthDate; }

    public double getRating() { return rating; }

    public void setRating(double rating) { this.rating = rating; }

    public int getTotalRides() { return totalRides; }

    public void setTotalRides(int totalRides) {
        this.totalRides = totalRides;
    }

    public double getTotalRatings() { return totalRatings; }

    public void setTotalRatings(double totalRatings) { this.totalRatings = totalRatings; }

    public void setProfilePictureFile(String profilePictureFile) {
        this.profilePictureFile = profilePictureFile;
    }

    public String getProfilePictureFile() {
        return profilePictureFile;
    }

    public CarClass getCarClass() { return carClass; }

    public void setCarClass(CarClass carClass) { this.carClass = carClass; }


    public long getTotalDriveTime() {
        return totalDriveTime;
    }

    public void setTotalDriveTime(long totalDriveTime) {
        this.totalDriveTime = totalDriveTime;
    }

    public LocalDateTime getLastVerificationDate() {
        return lastVerificationDate;
    }
    public void setLastVerificationDate(LocalDateTime lastVerificationDate) {
        this.lastVerificationDate = lastVerificationDate;
    }

    public Account getAccount() {
        return account;
    }

    public void setAccount(Account account) {
        this.account = account;
    }

    public List<Bewertung> getBewertungen() {
        return bewertungen;
    }

    public void setBewertungen(List<Bewertung> bewertungen) {
        this.bewertungen = bewertungen;
    }

    public void fuegeBewertungHinzu(Bewertung bewertung) {
        bewertungen.add(bewertung);
    }

    public double getDistanceDriver() {
        return distanceDriver;
    }

    public void setDistanceDriver(double distanceDriver) {
        this.distanceDriver = distanceDriver;
    }
}

