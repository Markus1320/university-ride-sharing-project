package gruppeO.backend.fahrsim;

import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

import org.springframework.messaging.simp.SimpMessagingTemplate;

import gruppeO.backend.RideRequest.RideRequest;
import gruppeO.backend.RideRequest.RideRequestRepository;
import gruppeO.backend.RideRequest.RideRequestStatus;
import gruppeO.backend.benutzerverwaltung.Role;
import gruppeO.backend.benutzerverwaltung.User;
import gruppeO.backend.benutzerverwaltung.UserRepository;
import gruppeO.backend.benutzerverwaltung.UserService;

public class FahrSimContainer {

	private final SimpMessagingTemplate simpMessagingTemplate;
	private final RideRequestRepository rideRequestRepository;
	private final UserRepository userRepository;

	private static final ConcurrentHashMap<Long, FahrSim> rideIdToFahrSimMap = new ConcurrentHashMap<>();

	public FahrSimContainer(SimpMessagingTemplate simpMessagingTemplate, RideRequestRepository rideRequestRepository,
			UserRepository userRepository) {
		this.simpMessagingTemplate = simpMessagingTemplate;
		this.rideRequestRepository = rideRequestRepository;
		this.userRepository = userRepository;
	}

	FahrSim getFahrSimByUserId(long userId) {
		User user = userRepository.findById(userId).orElseThrow();
		if (user.getRole() == Role.CUSTOMER) {

			Optional<RideRequest> optActiveRideRequest = rideRequestRepository.findByUserAndActive(userId);
			if (optActiveRideRequest.isPresent()) {
				RideRequest activeRideRequest = optActiveRideRequest.get();
				if (activeRideRequest.getStatus() != RideRequestStatus.ANGENOMMEN) {
					throw new IllegalArgumentException("Keine aktive Fahranfrage!");
				}
				long rideId = activeRideRequest.getId();
				rideIdToFahrSimMap.get(rideId);
			} else {
				throw new IllegalArgumentException("Keine aktive Fahranfrage!");
			}
		} else if (user.getRole() == Role.DRIVER) {

			Optional<RideRequest> activeRideRequest = rideRequestRepository.findByUserAndActiveDriver(userId);
			if (activeRideRequest.isPresent()) {

			} else {
				throw new IllegalArgumentException("Keine aktive Fahranfrage!");
			}

		}
	}
}
