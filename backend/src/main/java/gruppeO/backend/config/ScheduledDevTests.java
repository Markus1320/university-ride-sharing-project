package gruppeO.backend.config;

import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.Optional;

import org.springframework.context.annotation.Configuration;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.scheduling.annotation.Scheduled;

import gruppeO.backend.RideRequest.RouteInfo;
import gruppeO.backend.RideRequest.RouteService;
import gruppeO.backend.benutzerverwaltung.User;
import gruppeO.backend.benutzerverwaltung.UserRepository;
import gruppeO.backend.benutzerverwaltung.UserService;
import gruppeO.backend.RideRequest.RideRequest;
import gruppeO.backend.RideRequest.RideRequestRepository;
import gruppeO.backend.RideRequest.RideRequestStatus;

@Configuration
@EnableScheduling
public class ScheduledDevTests {
    private final SimpMessagingTemplate simpMessagingTemplate;
    private final RouteService routeService;
    private final RideRequestRepository rideRequestRepository;
    private final UserRepository userRepository;

    public ScheduledDevTests(SimpMessagingTemplate simpMessagingTemplate, RouteService routeService,
            RideRequestRepository rideRequestRepository, UserRepository userRepository) {
        this.simpMessagingTemplate = simpMessagingTemplate;
        this.routeService = routeService;
        this.rideRequestRepository = rideRequestRepository;
        this.userRepository = userRepository;
    }

    // @Scheduled(initialDelay = 45 * 1000, fixedDelay = 1000)
    // public void sendToAnna() {
        // System.out.println("sending to Max");
        // LocalDateTime timestamp = LocalDateTime.now();
        // simpMessagingTemplate.convertAndSendToUser("Max", "/topic/chat", "hi Markus: "
        // + timestamp.toString());
        // simpMessagingTemplate.convertAndSendToUser("Max", "/topic/listen", "Max: " +
        // timestamp.toString());

        // User lisa = userRepository.findByUsername("Lisa").orElseThrow();
        // Optional<RideRequest> rideRequest = rideRequestRepository.findByUserId(3);
        // if (rideRequest.isPresent() && rideRequest.get().isActive()) {
        //     rideRequest.get().setFahrerRQ(lisa);
        //     rideRequest.get().setStatus(RideRequestStatus.ANGENOMMEN);
        //     rideRequestRepository.save(rideRequest.get());
        //     System.out.println("Lisa zu Jacks Fahranfrage als Fahrer hinzugefügt");
        // }

        // // 51.455643, 7.011555, 50.937531, 6.960279
        // // 51.458296, 7.016224, 50.937682, 6.956738,
        // //51.464933/7.001408
        // RouteInfo routeInfo = routeService.getRoute(new double[]{7.011555,
        // 51.455643}, new double[]{6.960279, 50.937531});
        // System.out.println(routeInfo.getDistance());
        // System.out.println(routeInfo.getDuration());
        // System.out.println(Arrays.deepToString(routeInfo.getRouteCoords()));
        //
        // RideRequest rideRequest = rideRequestRepository.findByUserAndActive(2).get();
        // System.out.println(rideRequest.getRouteInfo().getDistance());
    // }

}
