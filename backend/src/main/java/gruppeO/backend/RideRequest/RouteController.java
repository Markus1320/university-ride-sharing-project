package gruppeO.backend.RideRequest;

import java.security.Principal;
import java.util.Optional;

import org.hibernate.mapping.Map;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import gruppeO.backend.RideRequest.RequestTemplates.RouteRequest;
import gruppeO.backend.benutzerverwaltung.UserRepository;
import gruppeO.backend.benutzerverwaltung.UserService;
import gruppeO.backend.benutzerverwaltung.User;
import gruppeO.backend.benutzerverwaltung.Role;

@RestController
@RequestMapping("/api/routing")
public class RouteController {

    private final RouteService routeService;
    private final UserRepository userRepository;
    private final RideRequestRepository rideRequestRepository;
    private final RideRequestService rideRequestService;

    public RouteController(RouteService routeService, UserRepository userRepository,
            RideRequestRepository rideRequestRepository, RideRequestService rideRequestService) {
        this.routeService = routeService;
        this.userRepository = userRepository;
        this.rideRequestRepository = rideRequestRepository;
        this.rideRequestService = rideRequestService;
    }

    @PostMapping("/getRoute")
    ResponseEntity<String> getRoute(@RequestBody RouteRequest coordinates, Principal principal) {

        User user = userRepository.findByUsername(principal.getName()).orElseThrow();
        Optional<RideRequest> activeRideRequest = switch (user.getRole()) {
            case Role.CUSTOMER -> rideRequestRepository.findByUserAndActive(user.getId());
            case Role.DRIVER -> rideRequestRepository.findByUserAndActiveDriver(user.getId());
        };

        if (activeRideRequest.isPresent()) {
            return ResponseEntity.ok(activeRideRequest.get().getRouteGeoJson());
        }

        try {

            RouteInfo routeInfo = routeService.getRoute(coordinates);
            if (user.getRole() == Role.CUSTOMER) {
                rideRequestService.createOrUpdateTemporaryRideRequest(routeInfo, user.getId());
            }

            String response = routeInfo.getRouteGeoJson();
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @PostMapping("/getPOIs")
    ResponseEntity<String> getPOIs(@RequestBody String request) {
        try {
            System.out.println(request);
            String response = routeService.getPOIs(request);
            System.out.println(response);
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }

    }

    @GetMapping("/getAddressCoordinates")
    ResponseEntity<String> getAddressCoordinates(@RequestParam("text") String address) {
        try {
            System.out.println(address);
            String response = routeService.getAddressCoordinates(address);
            System.out.println(response);
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }

    }

}
