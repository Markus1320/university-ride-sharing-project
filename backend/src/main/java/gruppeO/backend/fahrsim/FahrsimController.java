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

@RestController
public class FahrsimController {

	private final SimpMessagingTemplate simpMessagingTemplate;
	// private final FahrSim fahrSim;

	public FahrsimController(SimpMessagingTemplate simpMessagingTemplate) {
		this.simpMessagingTemplate = simpMessagingTemplate;
		// this.fahrSim = new FahrSim(simpMessagingTemplate);
	}

	@PostMapping("/api/fahrsim/register")
	public ResponseEntity<String> startFahrsim(Principal principal) {
		System.out.println("Fahrsim registered for " + principal.getName());
		// fahrSim.incrementRegisteredUsers();
		return ResponseEntity.ok("Success");
	}

	// @PostMapping("/api/fahrsim/start")
	// public ResponseEntity<String> startFahrsim() {
	// System.out.println("Fahrt gestarted!");
	// FahrSim fahrSim = new FahrSim();
	// fahrSim.start();
	// return ResponseEntity.ok("Success");
	// }

	@MessageMapping("/send")
	public String echo(@Payload String message, Principal principal) {
		System.out.println(principal.getName() + ": Inside /send " + message);
		System.out.println("^" + message + "^");
		System.out.println(message.equals("START"));
		if (message.equals("START")) {
			System.out.println(principal.getName() + ": Inside if" + message);
			// fahrSim.startSim();
		} else if (message.equals("PAUSE")) {
			// fahrSim.pauseSim();
		} else if (message.startsWith("SPEED:")) {
			String split[] = message.split(":");
			int speed = Integer.valueOf(split[1]);
			// fahrSim.updateSpeed(speed);
		}
		return message;
	}
}
