package gruppeO.backend.RideRequest;

//import gruppeO.backend.TripPlanning.TripPlanningService;
import gruppeO.backend.benutzerverwaltung.Role;
import gruppeO.backend.benutzerverwaltung.User;
import gruppeO.backend.benutzerverwaltung.UserDTO;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import static gruppeO.backend.benutzerverwaltung.userprofile.CarClass.*;
import static gruppeO.backend.config.TestRoute.distance;

@Service
public class RideRequestService {
    private final RideRequestRepository repository;
   // private final TripPlanningService tripPlanningService;

    public RideRequestService(RideRequestRepository repository){
    //TripPlanningService tripPlanningService
        this.repository = repository;
       // this.tripPlanningService = tripPlanningService;
    }

    public void createRideRequest(RideRequestDTO rideRequest, User user) {

        Optional<RideRequest> exists = this.repository.findByUserAndActive(user.getId());
        //Rolle überprüfen
        if (user.getRole() == Role.DRIVER) {
            throw new validateRideRequestException("Fahrer dürfen keine Fahranfrage stellen");
        }
        //prüfen ob bereits eine Fahranfrage exixtiert
        if (exists.isPresent()) {
            throw new validateRideRequestException("Sie haben bereits eine aktive Fahranfrage");
        }
        //Methodenaufruf der die Eingaben überprüft
        validateRideRequest(rideRequest);


        //Fahranfrage erstellen
        RideRequest newRideRequest = new RideRequest();
        newRideRequest.setStartLat(rideRequest.getStartDTO()[0]);
        newRideRequest.setStartLng(rideRequest.getStartDTO()[1]);
        newRideRequest.setEndLat(rideRequest.getEndDTO()[0]);
        newRideRequest.setEndLng(rideRequest.getEndDTO()[1]);
        newRideRequest.setCarClass(rideRequest.getCarClassDTO());
        newRideRequest.setStatus(RideRequestStatus.AKTIV);
        newRideRequest.setActive(true);
        newRideRequest.setKundeRQ(user);
        RouteService routeService = new RouteService();
       newRideRequest.setRouteInfo(routeService.getRoute(rideRequest.getStartDTO(),rideRequest.getEndDTO()));
       double price=calculatePrice(rideRequest,newRideRequest.getRouteInfo());
        newRideRequest.setPrice(price);
        //Fahrplanung
        /*
        newRideRequest.setPrice(rideRequest.getPriceDTO());
        newRideRequest.setDistance(rideRequest.getDistanceDTO());
        newRideRequest.getDuration(rideRequest.getDurationDTO());
        */


        //specihern der Fahranfrage
        this.repository.save(newRideRequest);
        //tripPlanningService.savePlanTrip(newRideRequest);


    }



//prüfen der Eingaben der Fahranfrage
    public void validateRideRequest(RideRequestDTO rideRequest){
        //Logik der Koordianten:
        if (rideRequest.getStartDTO() == null || rideRequest.getStartDTO().length != 2 || rideRequest.getEndDTO() == null || rideRequest.getEndDTO().length !=2) {
            throw new validateRideRequestException("Bitte zwei gültige Korrdinaten eingeben.");
        }
        //Breitengrad überprüfen
        if(rideRequest.getStartDTO()[0]>90||rideRequest.getEndDTO()[0]>90||rideRequest.getStartDTO()[0]<-90||rideRequest.getEndDTO()[0]<-90){
            throw new validateRideRequestException("Die Breitengerade existieren nicht");
        }
        //Längengrad überprüfen
        if(rideRequest.getStartDTO()[1]>180||rideRequest.getEndDTO()[1]>180||rideRequest.getStartDTO()[1]<-180||rideRequest.getEndDTO()[1]<-180){
            throw new validateRideRequestException(("Die Längengeraden existieren nicht"));
        }

//Start und Ziel überprüfen
        if(rideRequest.getStartDTO()[0]==rideRequest.getEndDTO()[0] && rideRequest.getStartDTO()[1]==rideRequest.getEndDTO()[1]) {
            throw new validateRideRequestException("Ziel und Start sollten nicht gleich sein!");
        }
        //gültiger CarClass angeben
        if (rideRequest.getCarClassDTO() == null) {
            throw new validateRideRequestException("Bitte Fahrzeug Klasse eingeben");
        }
    }

public double calculatePrice(RideRequestDTO rideRequest,RouteInfo routeInfo){
    double rate=0;
    switch(rideRequest.getCarClassDTO()){
        case SMALL:
            rate=1.0;
            break;
        case MEDIUM:
            rate=2.0;
            break;
        case DELUXE:
            rate=12.0;
    }
    return rate* routeInfo.getDistance();
}



    //aktive Fahranfrage prüfen

    public RideRequestDTO activeRideRequest(UserDTO user) {
        Optional<RideRequest> exists = repository.findByUserAndActive(user.getId());
        if (exists.isPresent()) {
            RideRequest activeRideRequest = exists.get();
            RideRequestDTO activeRideRequestDTO =
                    new RideRequestDTO(
                    new double[]{activeRideRequest.getStartLat(), activeRideRequest.getStartLng()},
                    new double[]{activeRideRequest.getEndLat(), activeRideRequest.getEndLng()},
                   activeRideRequest.isActive(),
                     activeRideRequest.getCarClass(),user,
                            activeRideRequest.getStatus()
            );
            return activeRideRequestDTO;
        }
        return null;
    }



    // löschen
    public void deleteRideRequest(User user) {
        Optional<RideRequest> exists = this.repository.findByUserAndActive(user.getId());
        //wenn ein Nutzer gefunden wurde, mit aktiver Fahranfrage
        if (exists.isPresent()) {
            if(exists.get().getStatus()==RideRequestStatus.ANGENOMMEN){
                throw new IllegalArgumentException("Sie haben die Fahrnafrae bereits angenommen.");
            }
            //diese holen und
            RideRequest deleteRideRequest = exists.get();
            //löschen der Fahranfrage
            this.repository.delete(deleteRideRequest);
        } else {
            throw new IllegalStateException("Keine aktive Fahranfrage vorhanden.");//neu
        }
    }
    public Optional<RideRequest> getById(Long id) {
        return repository.findById(id);
    }

    //Distanz berechnen
    public double calculateDistance(double startLat, double startLng, double endLat, double endLng) {

        final int Radius = 6371;

        double latDistance = Math.toRadians(endLat - startLat);
        double lngDistance = Math.toRadians(endLng - startLng);

        //Formel
        double a = Math.pow(Math.sin(latDistance / 2), 2) +
                Math.pow(Math.sin(lngDistance / 2), 2) *
                        Math.cos(startLat) *
                        Math.cos(endLat);

        double c = 2 * Math.asin(Math.sqrt(a));
        return Radius * c;
    }

    public List<RideRequest> findAll() { return repository.findAll(); }

    public List<RideRequestDTO> getAllRideRequestDTO(double driverLat, double driverLng) {
        List<RideRequestDTO> dtos = new ArrayList<>();
        List<RideRequest> rideRequests = repository.findAll();

        for (RideRequest ride : rideRequests) {
            RideRequestDTO dto = new RideRequestDTO();
            dto.setId(ride.getId());
            dto.setCreatedDateTimeDTO(ride.getCreatedDateTime());
            dto.setDistanceDTO(calculateDistance(driverLat, driverLng, ride.getStartLat(), ride.getStartLng()));
            dto.setUserDTO(new UserDTO(ride.getKundeRQ()));
            dto.setCustomerRatingDTO(ride.getCustomerRating());
            dto.setCarClassDTO(ride.getCarClass());
            dtos.add(dto);
        }
        return dtos;
    }

}
