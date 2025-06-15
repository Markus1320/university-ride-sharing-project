package gruppeO.backend.fahrsim;

import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Service;
import org.springframework.web.context.annotation.ApplicationScope;

import gruppeO.backend.RideRequest.RideRequest;
import gruppeO.backend.RideRequest.RideRequestRepository;
import gruppeO.backend.RideRequest.RideRequestService;
import gruppeO.backend.RideRequest.RideRequestStatus;
import gruppeO.backend.benutzerverwaltung.Role;
import gruppeO.backend.benutzerverwaltung.User;
import gruppeO.backend.benutzerverwaltung.UserRepository;
import gruppeO.backend.benutzerverwaltung.UserService;

@Service
@ApplicationScope
public class FahrSimContainer {

	private final SimpMessagingTemplate simpMessagingTemplate;
	private final RideRequestRepository rideRequestRepository;
	private final UserRepository userRepository;
	private final RideRequestService rideRequestService;

	public static final ConcurrentHashMap<Long, FahrSim> rideIdToFahrSimMap = new ConcurrentHashMap<>();

	public FahrSimContainer(SimpMessagingTemplate simpMessagingTemplate, RideRequestRepository rideRequestRepository,
			UserRepository userRepository, RideRequestService rideRequestService) {
		this.simpMessagingTemplate = simpMessagingTemplate;
		this.rideRequestRepository = rideRequestRepository;
		this.userRepository = userRepository;
		this.rideRequestService = rideRequestService;
	}

	public FahrSim getFahrSimByUserId(long userId) {

		User user = userRepository.findById(userId).orElseThrow(() -> new IllegalArgumentException("User not found!"));

		RideRequest activeRideRequest;
		if (user.getRole() == Role.CUSTOMER) {
			activeRideRequest = rideRequestRepository.findByUserAndActive(userId).orElseThrow(() -> new IllegalArgumentException("Riderequest not found!"));
		} else if (user.getRole() == Role.DRIVER) {
			activeRideRequest = rideRequestRepository.findByUserAndActiveDriver(userId).orElseThrow(() -> new IllegalArgumentException("Riderequest not found!"));
		}	else {
			throw new IllegalArgumentException("User has no role?");
		}

		if (activeRideRequest.getStatus() != RideRequestStatus.ANGENOMMEN) {
			throw new IllegalArgumentException("Riderequest not accepted!");
		}

		long rideId = activeRideRequest.getId();
		FahrSim fahrSim = rideIdToFahrSimMap.get(rideId);
		if (fahrSim == null) {
			fahrSim = new FahrSim(simpMessagingTemplate, rideRequestService, activeRideRequest);
			rideIdToFahrSimMap.put(activeRideRequest.getId(), fahrSim);
		}

		return fahrSim;
	} 	
}
