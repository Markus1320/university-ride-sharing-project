package gruppeO.backend.benutzerverwaltung.userprofile;

import gruppeO.backend.benutzerverwaltung.Role;

import java.time.LocalDate;

public class DriverProfileDTO {

    private String username;
    private Role role;
    private String firstName;
    private String lastName;
    private String email;
    private LocalDate birthDate;
    private String profilePictureURL;
    private double rating;
    private int totalRides;
    private CarClass carClass;

    public DriverProfileDTO(Driver driver) {
        this.username = driver.getUsername();
        this.role = driver.getRole();
        this.firstName = driver.getFirstName();
        this.lastName = driver.getLastName();
        this.email = driver.getEmail();
        this.birthDate = driver.getBirthDate();
        this.profilePictureURL = driver.getProfilePictureURL();
        this.rating = driver.getRating();
        this.totalRides = driver.getTotalRides();
        this.carClass = driver.getCarClass();
    }

    // Getter & Setter (optional für JSON-Serialization)


    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public Role getRole() {
        return role;
    }

    public void setRole(Role role) {
        this.role = role;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public LocalDate getBirthDate() {
        return birthDate;
    }

    public void setBirthDate(LocalDate birthDate) {
        this.birthDate = birthDate;
    }

    public String getProfilePictureURL() {
        return profilePictureURL;
    }

    public void setProfilePictureURL(String profilePictureURL) {
        this.profilePictureURL = profilePictureURL;
    }

    public double getRating() {
        return rating;
    }

    public void setRating(double rating) {
        this.rating = rating;
    }

    public int getTotalRides() {
        return totalRides;
    }

    public void setTotalRides(int totalRides) {
        this.totalRides = totalRides;
    }

    public CarClass getCarClass() {
        return carClass;
    }

    public void setCarClass(CarClass carClass) {
        this.carClass = carClass;
    }
}
