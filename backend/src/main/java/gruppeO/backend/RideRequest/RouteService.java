package gruppeO.backend.RideRequest;

import java.util.Arrays;
import java.util.Map;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

@Service
public class RouteService {
    private String apiKey = "5b3ce3597851110001cf624855cb912352414f98b6b40f68a39b374d";
    private RestClient restClient;
    private ObjectMapper objectMapper;

    public record RouteRequest(
            double[][] coordinates) {
    };

    public RouteService() {
        this.restClient = RestClient.create();
        this.objectMapper = new ObjectMapper();
    }

    public RouteInfo getRoute(double[] start, double[] end) {
        RouteRequest routeRequest = new RouteRequest(new double[][] { start, end });

        String response = restClient.post()
                .uri("https://api.openrouteservice.org/v2/directions/driving-car/geojson")
                .header("Authorization", apiKey)
                .header("Content-Type", "application/json")
                .body(routeRequest)
                .retrieve()
                .body(String.class);

        try {

            JsonNode jsonNode = objectMapper.readTree(response);
            double distance = jsonNode.path("features").path(0).path("properties").path("summary").path("distance")
                    .asDouble();
            double duration = jsonNode.path("features").path(0).path("properties").path("summary").path("duration")
                    .asDouble();
            double[][] routeCoords = objectMapper.convertValue(
                    jsonNode.path("features").path(0).path("geometry").path("coordinates"), double[][].class);

            RouteInfo routeInfo = new RouteInfo();
            routeInfo.setDistance(distance);
            routeInfo.setDuration(duration);
            routeInfo.setRouteCoords(routeCoords);

            return routeInfo;
        } catch (Exception e) {
            throw new RuntimeException("Couldn't parse json");
        }

    }

}
