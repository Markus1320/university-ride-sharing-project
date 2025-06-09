package gruppeO.backend.config;

import java.time.LocalDateTime;
import java.util.Arrays;

import org.springframework.context.annotation.Configuration;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.scheduling.annotation.Scheduled;

import gruppeO.backend.RideRequest.RouteInfo;
import gruppeO.backend.RideRequest.RouteService;

import gruppeO.backend.RideRequest.RideRequest;
import gruppeO.backend.RideRequest.RideRequestRepository;

@Configuration
@EnableScheduling
public class ScheduledDevTests {
    private final SimpMessagingTemplate simpMessagingTemplate;
    private final RouteService routeService;
    private final RideRequestRepository rideRequestRepository;

    public ScheduledDevTests(SimpMessagingTemplate simpMessagingTemplate, RouteService routeService, RideRequestRepository rideRequestRepository) {
        this.simpMessagingTemplate = simpMessagingTemplate;
        this.routeService = routeService;
        this.rideRequestRepository = rideRequestRepository;
    }

    @Scheduled(initialDelay = 5000)
    public void sendToAnna() {
        LocalDateTime timestamp = LocalDateTime.now();
        simpMessagingTemplate.convertAndSendToUser("Anna", "/topic/listen", "Anna: " + timestamp.toString());
        simpMessagingTemplate.convertAndSendToUser("Max", "/topic/listen", "Max: " + timestamp.toString());

        // // 51.455643, 7.011555, 50.937531, 6.960279 
        // // 51.458296, 7.016224, 50.937682, 6.956738,
        // //51.464933/7.001408
        // RouteInfo routeInfo = routeService.getRoute(new double[]{7.011555, 51.455643}, new double[]{6.960279, 50.937531});
        // System.out.println(routeInfo.getDistance());
        // System.out.println(routeInfo.getDuration());
        // System.out.println(Arrays.deepToString(routeInfo.getRouteCoords()));
        //
        RideRequest rideRequest = rideRequestRepository.findByUserAndActive(2).get();
        //System.out.println(rideRequest.getRouteInfo().getDistance());
    }

}
