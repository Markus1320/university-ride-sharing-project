package gruppeO.backend.RideRequest;

import gruppeO.backend.benutzerverwaltung.Role;
import gruppeO.backend.benutzerverwaltung.User;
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
        if(user.getRole()== Role.DRIVER){
         throw new IllegalArgumentException("Fahrer dürfen keine Fahranfrage stellen")  ;
        }
        //prüfen ob bereits eine Fahranfrage exixtiert
        if (exists.isPresent()) {
            throw new IllegalArgumentException("Sie haben bereits eine aktive Fahranfrage");
        }
        //Fahranfrage erstellen
        RideRequest newRideRequest = new RideRequest();
        newRideRequest.setStartLat(rideRequest.getStartDTO()[0]);
        newRideRequest.setStartLng(rideRequest.getStartDTO()[1]);
        newRideRequest.setEndLat(rideRequest.getEndDTO()[0]);
        newRideRequest.setEndLng(rideRequest.getEndDTO()[1]);
        newRideRequest.setCarClass(rideRequest.getCarClassDTO());
        newRideRequest.setActive(true);
        newRideRequest.setUser(user);

        proveRideRequest(newRideRequest);

        this.repository.save(newRideRequest);


    }

     //prüfen der Fahranfrage
    public void proveRideRequest(RideRequest rideRequest) {
        //start und Ziel sollten nicht übereinstimmen
        if (rideRequest.getStartLng() == rideRequest.getEndLng() && rideRequest.getStartLat() == rideRequest.getEndLat()) {
            throw new IllegalArgumentException("Start und Ziel sollten nicht gleich sein");
        }
        // gültiger Wert für Start
            if (rideRequest.getStartLng() == 0 || rideRequest.getStartLat() == 0) {
                throw new IllegalArgumentException("Bitte start eingeben");
            }
            //gültiger Wert für Ziel
            if (rideRequest.getEndLng() == 0 || rideRequest.getEndLat() == 0) {
                throw new IllegalArgumentException("Bitte Ziel eingeben");
            }
            //gültiger Wert für Autoklasse
            if (rideRequest.getCarClass() == null) {
                throw new IllegalArgumentException("Bitte carClass eingeben");
            }
        }



        // löschen
        public void deleteRideRequest (User user){
            Optional<RideRequest> exists = this.repository.findByUserAndActive(user.getId());
            if (exists.isPresent()) {
                System.out.println("Aktive Anfrage gefunden, wird deaktiviert.");//neu
                RideRequest deleteRideRequest = exists.get();
                this.repository.delete(deleteRideRequest);
            } else {//neu
                System.out.println("Keine aktive Anfrage gefunden.");//neu
                throw new IllegalStateException("Keine aktive Fahranfrage vorhanden.");//neu
            }
        }
        //aktive Fahranfrage prüfen

        public Optional<RideRequest> activeRideRequest (User user){
            return repository.findByUserAndActive(user.getId());
        }


}
