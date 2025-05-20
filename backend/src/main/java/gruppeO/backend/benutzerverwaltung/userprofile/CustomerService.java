package gruppeO.backend.benutzerverwaltung.userprofile;

import org.springframework.stereotype.Service;

//Service Klasse (Business Layer)
@Service
public class CustomerService {

    //Verbindung zur CustomerRepository
    private final CustomerRepository customerRepository;

    public CustomerService(CustomerRepository customerRepository) {this.customerRepository = customerRepository;}

    //erstellt ein neues CustomerProfileDTO-Objekt (new CustomerProfileDTO()),
    //kopiert dann ausgewählte Felder aus dem Customer-Objekt,
    //und gibt das DTO zurück.
    public CustomerProfileDTO toDTO(Customer customer) {
        CustomerProfileDTO dto = new CustomerProfileDTO(customer);
        dto.setUsername(customer.getUsername());
        dto.setRole(customer.getRole());
        dto.setFirstName(customer.getFirstName());
        dto.setLastName(customer.getLastName());
        dto.setEmail(customer.getEmail());
        dto.setBirthDate(customer.getBirthDate());
        dto.setProfilePictureFile(customer.getProfilePictureFile());
        dto.setRating(customer.getRating());
        dto.setTotalRides(customer.getTotalRides());
        return dto;
    }

}
