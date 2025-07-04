package gruppeO.backend.benutzerverwaltung;

import gruppeO.backend.benutzerverwaltung.userprofile.CarClass;

import java.math.BigDecimal;
import java.time.LocalDate;

//DTO, Data Transfer Objects: Zur datenübergabe zwischen Schichten
public class UserDTO {

    //Attribute die übergeben werden sollen
    private Long id;
    private String username;
    private Role role;
    private String firstName;
    private String lastName;
    private String email;
    private LocalDate birthDate;
    private String profilePictureFile;
    private double rating;
    private int totalRides;
    private CarClass carClass;
    private BigDecimal balance;
    private double distanceDriver;
    private long totalDriveTime;


    //Leerer Konstruktor für toDTO Methode
    public UserDTO() {}



    //Konstruktor
    public UserDTO(User user) {
        this.username = user.getUsername();
        this.role = user.getRole();
        this.firstName = user.getFirstName();
        this.lastName = user.getLastName();
        this.email = user.getEmail();
        this.birthDate = user.getBirthDate();
        this.profilePictureFile = user.getProfilePictureFile();
        this.rating = user.getRating();
        this.totalRides = user.getTotalRides();
        this.carClass = user.getCarClass();
        this.balance = user.getAccount().getBalance();
        this.distanceDriver = user.getDistanceDriver();

    }

    //Getter und Setter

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

    public String getProfilePictureFile() {
        return profilePictureFile;
    }

    public void setProfilePictureFile(String profilePictureFile) {
        this.profilePictureFile = profilePictureFile;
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

    public CarClass getCarClass() { return carClass; }

    public void setCarClass(CarClass carClass) { this.carClass = carClass; }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public BigDecimal getBalance() {
        return balance;
    }

    public void setBalance(BigDecimal balance) {
        this.balance = balance;
    }

    public double getDistanceDriver() {
        return distanceDriver;
    }

    public void setDistanceDriver(double distanceDriver) {
        this.distanceDriver = distanceDriver;
    }

    public long getTotalDriveTime() {
        return totalDriveTime;
    }

    public void setTotalDriveTime(long totalDriveTime) {
        this.totalDriveTime = totalDriveTime;
    }
}
