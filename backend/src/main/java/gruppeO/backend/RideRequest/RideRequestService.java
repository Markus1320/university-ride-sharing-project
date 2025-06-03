package gruppeO.backend.RideRequest;

import gruppeO.backend.benutzerverwaltung.Role;
import gruppeO.backend.benutzerverwaltung.User;
import gruppeO.backend.benutzerverwaltung.UserDTO;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class RideRequestService {
    private final RideRequestRepository repository;

    public RideRequestService(RideRequestRepository repository) {
        this.repository = repository;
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
        newRideRequest.setUser(user);
        //specihern der Fahranfrage
        this.repository.save(newRideRequest);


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

}
