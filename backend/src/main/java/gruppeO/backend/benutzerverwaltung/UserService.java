package gruppeO.backend.benutzerverwaltung;

import gruppeO.backend.benutzerverwaltung.userprofile.Customer;
import gruppeO.backend.benutzerverwaltung.userprofile.CustomerService;
import gruppeO.backend.benutzerverwaltung.userprofile.Driver;
import gruppeO.backend.benutzerverwaltung.userprofile.DriverService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

//Service Klasse (Business Layer)
@Service
public class UserService {

    private final UserRepository userRepository;
    //Um die DTO's von Customer und Driver zu erstellen
    private final CustomerService customerService;
    private final DriverService driverService;

    public UserService(UserRepository userRepository,
                       CustomerService customerService,
                       DriverService driverService) {
        this.userRepository = userRepository;
        this.customerService = customerService;
        this.driverService = driverService;
    }

    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    public List<User> getUsersByEmail(String email) {
        return userRepository.findAllByEmail(email);
    }

    public Optional<User> getUserByUsername(String username) {
        return userRepository.findByUsername(username);
    }

    //public Optional<User> getUserById(long userId) {
    //     return userRepository.findById(userId);
    //}

    public User createUser(User user) {
        return userRepository.save(user);
    }

    public UserDTO getUserByID(long userId) {
        Optional<User> user = userRepository.findById(userId);
        if (user.isEmpty()) {
            throw new RuntimeException("User not found");
        }
        return toDTO(user.get());
    }

    //Um profile aufzurufen, leitet weiter an Customer oder Driver je nachdem
    public UserDTO getUserProfileByUsername(String username) {
        User user = userRepository.findByUsername(username).orElseThrow(() -> new RuntimeException("User not found"));

        return new UserDTO(user);

//        if (user instanceof Customer) {
//            return customerService.toDTO((Customer) user);
//        } else if (user instanceof Driver) {
//            return driverService.toDTO((Driver) user);
//        } else {
//            return toDTO(user);
//        }
    }

    public List<UserDTO> getAllUserProfiles() {
        List<User> users = userRepository.findAll();
        List<UserDTO> userDTOs = new ArrayList<>();

        for (User user : users) {
            userDTOs.add(toDTO(user));
        }
        return userDTOs;
    }

    //erstellt ein neues UserDTO-Objekt (new UserDTO()),
    //kopiert dann ausgewählte Felder aus dem User-Objekt,
    //und gibt das DTO zurück.
    public UserDTO toDTO(User user) {
        UserDTO dto = new UserDTO();
        dto.setUsername(user.getUsername());
        dto.setRole(user.getRole());
        dto.setFirstName(user.getFirstName());
        dto.setLastName(user.getLastName());
        dto.setEmail(user.getEmail());
        dto.setBirthDate(user.getBirthDate());
        dto.setProfilePictureFile(user.getProfilePictureFile());
        dto.setRating(user.getRating());
        dto.setTotalRides(user.getTotalRides());
        dto.setCarClass(user.getCarClass());
        dto.setId(user.getId());
        // dto.setBalance(user.getAccount().getFormattedBalance());
        return dto;
    }

}
