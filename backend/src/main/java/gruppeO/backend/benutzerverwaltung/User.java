package gruppeO.backend.benutzerverwaltung;


import jakarta.persistence.*;

import java.time.LocalDate;

import java.time.LocalDateTime;

@Entity
//Vererbungsstrategie: Getrennte Klassen mit Fremdschlüsselbeziehung verbunden
@Inheritance(strategy = InheritanceType.JOINED)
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
    private String firstName;
    private String lastName;
    @Enumerated(EnumType.STRING)
    private Role role;
    private LocalDate birthDate;
    private String profilePictureURL;
    private double rating;
    private int totalRides;
    private double totalRatings;
    // Als Base64 encodiert
    private String profilePictureFile;

    public User() {}

    public User(String username, String email, String password, String firstName, String lastName, LocalDate birthDate, Role role, String profilePictureFile, boolean otpVerified) {
        this.username = username;
        this.email = email;
        this.password = password;
        this.firstName = firstName;
        this.lastName = lastName;
        this.birthDate = birthDate;
        this.role = role;
        this.profilePictureFile = profilePictureFile;
        this.otpVerified = otpVerified;
    }

    //Konstruktor mit allen Attributen
    public User(String username, String email, String password, String firstName, String lastName, LocalDate birthDate, Role role, double rating, int totalRides, double totalRatings, String profilePictureFile, boolean otpVerified) {
        this.username = username;
        this.email = email;
        this.password = password;
        this.firstName = firstName;
        this.lastName = lastName;
        this.birthDate = birthDate;
        this.role = role;
        this.rating = rating;
        this.totalRides = totalRides;
        this.totalRatings = totalRatings;
        this.profilePictureFile = profilePictureFile;
        this.otpVerified = otpVerified;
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

    public String getProfilePictureURL() { return profilePictureURL; }

    public void setProfilePictureURL(String profilePictureURL) { this.profilePictureURL = profilePictureURL; }

    public double getRating() { return rating; }

    public void setRating(double rating) { this.rating = rating; }

    public int getTotalRides() { return totalRides; }

    public void setTotalRides(int totalRides) {
        this.totalRides = totalRides;
    }

    public double getTotalRatings() { return totalRatings; }

    public void setTotalRatings(double totalRatings) { this.totalRatings = totalRatings; }

    public String getProfilePictureFile() { return profilePictureFile; }

    public void setProfilePictureFile(String profilePictureFile) { this.profilePictureFile = profilePictureFile; }
}
