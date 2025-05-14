package gruppeO.backend.RideRequest;

import gruppeO.backend.benutzerverwaltung.userprofile.CarClass;

public class RideRequestDTO {
    private double [] startDTO= new double[2];
    private double [] endDTO= new double[2];
    private boolean active;
    private CarClass carClassDTO;

    public double[] getStartDTO() {
        return startDTO;
    }

    public void setStartDTO(double[] startDTO) {
        this.startDTO = startDTO;
    }

    public double[] getEndDTO() {
        return endDTO;
    }

    public void setEndDTO(double[] endDTO) {
        this.endDTO = endDTO;
    }

    public CarClass getCarClassDTO() {
        return carClassDTO;
    }

    public void setCarClassDTO(CarClass carClassDTO) {
        this.carClassDTO = carClassDTO;
    }

   public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;

    }

    public RideRequestDTO() {
    }
    public RideRequestDTO(double [] startDTO, double [] endDTO,boolean active, CarClass carClassDTO) {
        this.startDTO = startDTO;
        this.endDTO = endDTO;
        this.active = active;
        this.carClassDTO = carClassDTO;
    }

}
