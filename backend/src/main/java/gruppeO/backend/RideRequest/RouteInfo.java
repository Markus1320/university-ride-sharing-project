package gruppeO.backend.RideRequest;

public class RouteInfo {
    private double[][] routeCoords;
    private double distance;
    private double duration;
    private String routeGeoJson;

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

    public void setDistance(double distance) {
        this.distance = distance;
    }

    public void setDuration(double duration) {
        this.duration = duration;
    }
}
