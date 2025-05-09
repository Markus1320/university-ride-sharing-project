package gruppeO.backend.RideRequest;

import gruppeO.backend.benutzerverwaltung.userprofile.CarClass;

public class RideRequestDTO {
    private double [] start= new double[2];
    private double [] end= new double[2];
    private long userId;
    private CarClass carClass;

    public double[] getStart() {
        return start;
    }

    public void setStart(double[] start) {
        this.start = start;
    }

    public double[] getEnd() {
        return end;
    }

    public void setEnd(double[] end) {
        this.end = end;
    }

    public CarClass getCarClass() {
        return carClass;
    }

    public void setCarClass(CarClass carClass) {
        this.carClass = carClass;
    }

    public long getUserId() {
        return userId;
    }

    public void setUserId(long userId) {
        this.userId = userId;
    }
}
