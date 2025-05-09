package gruppeO.backend.benutzerverwaltung.userprofile;

import gruppeO.backend.benutzerverwaltung.Role;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CustomerService {

    public final CustomerRepository customerRepository;

    public CustomerService(CustomerRepository customerRepository) {this.customerRepository = customerRepository;}

    public List<Customer> getAllCustomers() { return customerRepository.findAll(); }

    public List<Customer> getCustomersByUsername(String username) {
        return customerRepository.findAllByUsername(username);
    }

    public Optional<Customer> getCustomerByUsername(String username) {
        return customerRepository.findByUsername(username);
    }

    public Customer saveCustomer(Customer customer) {
        customer.setRole(Role.CUSTOMER);
        return customerRepository.save(customer);
    }
}
