package gruppeO.backend.fahrsim;

import java.math.BigDecimal;
import java.security.Principal;
import java.util.Arrays;

import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.messaging.handler.annotation.SendTo;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import gruppeO.backend.Account.Account;
import gruppeO.backend.RideRequest.RideRequestRepository;
import gruppeO.backend.RideRequest.RideRequestService;
import gruppeO.backend.RideRequest.RouteInfo;
import gruppeO.backend.RideRequest.RouteService;
import gruppeO.backend.RideRequest.RequestTemplates.RouteRequest;
import gruppeO.backend.benutzerverwaltung.Role;
import gruppeO.backend.benutzerverwaltung.User;
import gruppeO.backend.benutzerverwaltung.UserRepository;

@RestController
public class FahrSimController {

	private final FahrSimContainer fahrSimContainer;
	private final UserRepository userRepository;
	private final RideRequestRepository rideRequestRepository;
	private final RideRequestService rideRequestService;
	private final RouteService routeService;
	private final SimpMessagingTemplate simpMessagingTemplate;

	public FahrSimController(FahrSimContainer fahrSimContainer, UserRepository userRepository, RideRequestRepository rideRequestRepository, RouteService routeService, SimpMessagingTemplate simpMessagingTemplate, RideRequestService rideRequestService) {
		this.fahrSimContainer = fahrSimContainer;
		this.userRepository = userRepository;
		this.rideRequestRepository = rideRequestRepository;
		this.routeService = routeService;
		this.simpMessagingTemplate = simpMessagingTemplate;
		this.rideRequestService = rideRequestService;
	}

	@MessageMapping("/send")
	public void handleCommand(@Payload String message, Principal principal) {
		User user = userRepository.findByUsername(principal.getName()).orElseThrow(() -> new IllegalArgumentException("User not found"));
		long userId = user.getId();

		FahrSim fahrSim;
		try {
			fahrSim = fahrSimContainer.getFahrSimByUserId(userId);
		} catch (Exception e) {
			simpMessagingTemplate.convertAndSendToUser(user.getUsername(), "/topic/listen", e.getMessage());
			return;
		}

		if (message.equals("REGISTER")) {
			if (user.getRole() == Role.CUSTOMER) {
				fahrSim.registerCustomer();
				return;
			} else {
				fahrSim.registerDriver();
				return;
			}
		} else if (message.equals("START")) {
			fahrSim.startSim();
			return;
		} else if (message.equals("PAUSE")) {
			fahrSim.pauseSim();
			return;
		} else if (message.startsWith("SPEED:")) {
			String split[] = message.split(":");
			try {
			int speed = Integer.valueOf(split[1]);
			fahrSim.updateSpeed(speed);
			} catch (NumberFormatException e) {
				simpMessagingTemplate.convertAndSendToUser(user.getUsername(), "/topic/listen", e.getMessage());
			}
		}
	}

	@GetMapping("/api/fahrsim/getRemainingWaypointCoords")
	ResponseEntity<double[][]> getRemainingWaypointCoords(Principal principal) {
		FahrSim fahrSim;
		try {
			User user = userRepository.findByUsername(principal.getName()).orElseThrow(() -> new IllegalArgumentException("Nutzer nicht gefunden!"));
			long userId = user.getId();

			fahrSim = fahrSimContainer.getFahrSimByUserId(userId);
		} catch (Exception e) {
			return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
		}	
		
		double[][] result = fahrSim.getRemainingWaypointCoords();
		return new ResponseEntity<double[][]>(result, HttpStatus.OK);
	}

	@PostMapping("/api/fahrsim/recalculateRoute")
	ResponseEntity<String> recalculateRoute(@RequestBody RouteRequest coordinates, Principal principal) {
		FahrSim fahrSim;
		RouteInfo newRouteInfo;
		BigDecimal newPrice;
		try {
			User user = userRepository.findByUsername(principal.getName()).orElseThrow(() -> new IllegalArgumentException("Nutzer nicht gefunden!"));
			long userId = user.getId();
			if (user.getRole() != Role.CUSTOMER) {throw new IllegalArgumentException("Nur Kunden können die Fahrt ändern!");}

			fahrSim = fahrSimContainer.getFahrSimByUserId(userId);
			if (!fahrSim.isSimPaused()){throw new IllegalArgumentException("Die Fahrt hat noch nicht begonnen!");}
			if (!fahrSim.isSimPaused()){throw new IllegalArgumentException("Die Fahrt ist nicht pausiert!");}
			if (fahrSim.isSimFinished()){throw new IllegalArgumentException("Die Fahrt ist bereits beendet!");}

			System.out.println("[Recalculate] coordinates: " + Arrays.deepToString(coordinates.coordinates()) + " " + fahrSim.getCurrentPosition()[0] + " " + fahrSim.getCurrentPosition()[1]);
			if (!Arrays.equals(fahrSim.getCurrentPosition(), coordinates.coordinates()[0])){throw new IllegalArgumentException("Aktuelle Position ist falsch!");}

			newRouteInfo = routeService.getRoute(coordinates);	
			
            newPrice = rideRequestService.calculatePrice(fahrSim.getCarClass(), newRouteInfo.getDistance());
            Account customerAccount = user.getAccount();
            if (newPrice.compareTo(customerAccount.getBalance()) == 1) {throw new IllegalArgumentException("Sie haben nicht genug Guthaben!");}

		} catch (Exception e) {
			return ResponseEntity.badRequest().body(e.getMessage());
		}	
		
		System.out.println("[Recalculate] Just before fahrsim call " + Arrays.deepToString(coordinates.coordinates()));
		fahrSim.recalculate(newRouteInfo, newPrice);
		return ResponseEntity.ok(newRouteInfo.getRouteGeoJson());

	}
}
