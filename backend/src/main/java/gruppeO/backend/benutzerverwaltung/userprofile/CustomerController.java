//package gruppeO.backend.benutzerverwaltung.userprofile;
//
//import gruppeO.backend.benutzerverwaltung.Role;
//import gruppeO.backend.benutzerverwaltung.User;
//import org.springframework.http.HttpStatus;
//import org.springframework.http.ResponseEntity;
//import org.springframework.web.bind.annotation.*;
//
//import java.util.List;
//import java.util.Optional;
//
//@RestController
//@RequestMapping("/api/customers")
//@CrossOrigin(origins = "http://localhost:4200")
//public class CustomerController {
//
//    private final CustomerService customerService;
//
//    public CustomerController(CustomerService customerService) { this.customerService = customerService; }
//
//    @GetMapping
//    public List<Customer> getCustomers() { return customerService.getAllCustomers(); }
//
//    @GetMapping("/customer/{username}")
//    public List<Customer> getCustomerByUsername(@PathVariable String username) {
//        return customerService.getCustomersByUsername(username);
//    }
//
//    @PostMapping
//    public Customer addCustomer(@RequestBody Customer customer) {
//        customer.setRole(Role.CUSTOMER);
//        return customerService.saveCustomer(customer);
//    }
//
//
//    @GetMapping("/profile/{username}")
//    public ResponseEntity<?> getCustomerProfile(@PathVariable String username) {
//        Optional<Customer> optionalCustomer = customerService.getCustomerByUsername(username);
//
//        if (optionalCustomer.isPresent()) {
//            Customer customer = optionalCustomer.get();
//            CustomerProfileDTO dto = new CustomerProfileDTO(customer);
//            return ResponseEntity.ok(dto);
//        } else {
//            return ResponseEntity.status(HttpStatus.NOT_FOUND)
//                    .body("Customer with username '" + username + "' not found.");
//        }
//    }
//
//
//}
