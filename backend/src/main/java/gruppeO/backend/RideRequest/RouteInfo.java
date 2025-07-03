package gruppeO.backend.RideRequest;

import java.util.Arrays;

public class RouteInfo {
    private double[][] routeCoords;
    private double distance;
    private double duration;
    private String routeGeoJson;
    private double[][] queryCoords;

    public double[][] getRouteCoords() {
        return routeCoords;
    }

    public double getDistance() {
        return distance;
    }

    public double getDuration() {
        return duration;
    }

    public String getRouteGeoJson() {
        return routeGeoJson;
    }

    public void setRouteGeoJson(String routeGeoJson) {
        this.routeGeoJson = routeGeoJson;
    }

    public void setRouteCoords(double[][] coords) {
        this.routeCoords = coords;
    }

    public double[][] getQueryCoords() {
        return queryCoords;
    }

    public void setQueryCoords(double[][] queryCoords) {
        this.queryCoords = queryCoords;
    }

    public void setDistance(double distance) {
        this.distance = distance;
    }

    public void setDuration(double duration) {
        this.duration = duration;
    }

    public double[][] getStops() {
        System.out.println("Query: " + Arrays.deepToString(queryCoords));

        if (queryCoords == null || queryCoords.length < 3) {
            return null;
        }

        return Arrays.copyOfRange(queryCoords, 1, queryCoords.length - 1);
    }
}
