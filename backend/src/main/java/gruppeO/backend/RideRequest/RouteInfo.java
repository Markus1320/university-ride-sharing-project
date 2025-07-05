package gruppeO.backend.RideRequest;

import java.util.Arrays;

public class RouteInfo {
    private double[][] routeCoords;
    private double distance;
    private double duration;
    private String routeGeoJson;
    private double[][] queryCoords;
    private double[][] waypoints;
    private int[] waypoint_indices;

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

    public double[][] getWaypoints() {
        return waypoints;
    }

    public void setWaypoints(double[][] waypoints) {
        this.waypoints = waypoints;
    }

    public int[] getWaypoint_indices() {
        return waypoint_indices;
    }

    public void setWaypoint_indices(int[] waypoint_indices) {
        this.waypoint_indices = waypoint_indices;
    }

    public void setDistance(double distance) {
        this.distance = distance;
    }

    public void setDuration(double duration) {
        this.duration = duration;
    }

    public double[][] getStops() {

        if (waypoints.length < 3) {
            return null;
        }

        return Arrays.copyOfRange(waypoints, 1, waypoints.length - 1);
    }
}
