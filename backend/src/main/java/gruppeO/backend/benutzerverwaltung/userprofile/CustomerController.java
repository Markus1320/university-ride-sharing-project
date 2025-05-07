package gruppeO.backend.benutzerverwaltung.userprofile;

import gruppeO.backend.benutzerverwaltung.Role;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/customers")
@CrossOrigin(origins = "http://localhost:4200")
public class CustomerController {

    private final CustomerService customerService;

    public CustomerController(CustomerService customerService) { this.customerService = customerService; }

    @GetMapping
    public List<Customer> getCustomers() { return customerService.getAllCustomers(); }

    @GetMapping("/customer/{username}")
    public List<Customer> getCustomerByUsername(@PathVariable String username) {
        return customerService.getCustomersByUsername(username);
    }

    @PostMapping
    public Customer addCustomer(@RequestBody Customer customer) {
        customer.setRole(Role.CUSTOMER);
        return customerService.saveCustomer(customer);
    }





}
