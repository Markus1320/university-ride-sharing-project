package gruppeO.backend.RideRequest;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Map;

import org.springframework.http.HttpStatusCode;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;
import org.springframework.web.util.UriBuilder;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

import gruppeO.backend.RideRequest.RequestTemplates.RouteRequest;
import gruppeO.backend.benutzerverwaltung.Role;
import gruppeO.backend.benutzerverwaltung.User;
import gruppeO.backend.benutzerverwaltung.UserRepository;
import gruppeO.backend.benutzerverwaltung.UserService;

@Service
public class RouteService {
    // private final UriBuilder uriBuilder;
    private final RideRequestService rideRequestService;
    private final UserService userService;
    private final UserRepository userRepository;

    private String apiKey = "5b3ce3597851110001cf624855cb912352414f98b6b40f68a39b374d";
    private RestClient restClient;
    private ObjectMapper objectMapper;

    public RouteService(RideRequestService rideRequestService, UserService userService, UserRepository userRepository) {
        this.rideRequestService = rideRequestService;
        this.restClient = RestClient.create();
        this.objectMapper = new ObjectMapper();
        this.userService = userService;
        this.userRepository = userRepository;
        // this.uriBuilder = uriBuilder;
    }

    public RouteInfo getRoute(RouteRequest coordinates) {

        String response = restClient.post()
                .uri("https://api.openrouteservice.org/v2/directions/driving-car/geojson")
                .header("Authorization", apiKey)
                .header("Content-Type", "application/json")
                .body(coordinates)
                .retrieve()
                .onStatus(HttpStatusCode::is4xxClientError,
                        (request, presponse) -> {
                            throw new IllegalArgumentException(
                                    "Route konnte nicht berechnet werden! Bitte überprüfen Sie ob alle Koordinaten nahe einer Straße sind.");
                        })
                .body(String.class);

        RouteInfo routeInfo = new RouteInfo();
        try {

            JsonNode jsonNode = objectMapper.readTree(response);
            double distance = jsonNode.path("features").path(0).path("properties").path("summary").path("distance")
                    .asDouble();
            double duration = jsonNode.path("features").path(0).path("properties").path("summary").path("duration")
                    .asDouble();
            double[][] routeCoords = objectMapper.convertValue(
                    jsonNode.path("features").path(0).path("geometry").path("coordinates"), double[][].class);

            int[] waypoint_indices = objectMapper.convertValue(
                    jsonNode.path("features").path(0).path("properties").path("way_points"), int[].class);
            var waypoints = new ArrayList<double[]>();
            for (int waypoint_index : waypoint_indices) {
                waypoints.add(routeCoords[waypoint_index]);
            }

            routeInfo.setDistance(distance);
            routeInfo.setDuration(duration);
            routeInfo.setRouteCoords(routeCoords);
            routeInfo.setQueryCoords(coordinates.coordinates());
            routeInfo.setWaypoint_indices(waypoint_indices);
            routeInfo.setWaypoints(waypoints.toArray(new double[0][]));
            routeInfo.setRouteGeoJson(response);

        } catch (Exception e) {
            throw new RuntimeException("Couldn't parse json");
        }

        return routeInfo;
    }

    public String getPOIs(String request) {
        // RouteRequest routeRequest = new RouteRequest(new double[][] { start, end });

        String response = restClient.post()
                .uri("https://api.openrouteservice.org/pois")
                .header("Authorization", apiKey)
                .header("Content-Type", "application/json")
                .body(request)
                .retrieve()
                .body(String.class);

        return response;
    }

    public String getAddressCoordinates(String address) {
        // RouteRequest routeRequest = new RouteRequest(new double[][] { start, end });

        String response = restClient.get()
                .uri("https://api.openrouteservice.org/geocode/search?api_key=" + apiKey + "&text=" + address)
                // .path("https://api.openrouteservice.org/geocode/search")
                // .queryParam("api_key", apiKey)
                // .queryParam("text", address)
                // .build())
                .header("Authorization", apiKey)
                .header("Content-Type", "application/json")
                .retrieve()
                .body(String.class);

        return response;
    }

}
