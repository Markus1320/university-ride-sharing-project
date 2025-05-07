package gruppeO.backend.benutzerverwaltung.userprofile;

import gruppeO.backend.benutzerverwaltung.Role;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CustomerService {

    public final CustomerRepository customerRepository;

    public CustomerService(CustomerRepository customerRepository) {this.customerRepository = customerRepository;}

    public List<Customer> getAllCustomers() { return customerRepository.findAll(); }

    public List<Customer> getCustomersByUsername(String username) {
        return customerRepository.findAllByUsername(username);
    }

    public Customer saveCustomer(Customer customer) {
        customer.setRole(Role.CUSTOMER);
        return customerRepository.save(customer);
    }
}
