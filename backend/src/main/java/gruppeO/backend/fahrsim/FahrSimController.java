package gruppeO.backend.fahrsim;

import java.security.Principal;

import org.springframework.http.ResponseEntity;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.messaging.handler.annotation.SendTo;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

import gruppeO.backend.RideRequest.RideRequestRepository;
import gruppeO.backend.benutzerverwaltung.Role;
import gruppeO.backend.benutzerverwaltung.User;
import gruppeO.backend.benutzerverwaltung.UserRepository;

@RestController
public class FahrSimController {

	private final FahrSimContainer fahrSimContainer;
	private final UserRepository userRepository;
	private final RideRequestRepository rideRequestRepository;
	private final SimpMessagingTemplate simpMessagingTemplate;

	public FahrSimController(FahrSimContainer fahrSimContainer, UserRepository userRepository, RideRequestRepository rideRequestRepository, SimpMessagingTemplate simpMessagingTemplate) {
		this.fahrSimContainer = fahrSimContainer;
		this.userRepository = userRepository;
		this.rideRequestRepository = rideRequestRepository;
		this.simpMessagingTemplate = simpMessagingTemplate;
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
}
