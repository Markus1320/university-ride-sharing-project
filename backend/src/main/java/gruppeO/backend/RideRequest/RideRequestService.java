package gruppeO.backend.RideRequest;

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
        if (rideRequest.getUserId() != user.getId()) {
            throw new IllegalArgumentException("Sie dürfen keine Fahranfrage für einen anderen User erstellen");
        }
        //prüfen ob bereits eine Fahranfrage exixtiert
        if (exists.isPresent()) {
            throw new IllegalArgumentException("Sie haben bereits eine aktive Fahranfrage");
        }
        //Fahranfrage erstellen
        RideRequest newRideRequest = new RideRequest();


        newRideRequest.setStartLat(rideRequest.getStart()[0]);
        newRideRequest.setStartLng(rideRequest.getStart()[1]);
        newRideRequest.setEndLat(rideRequest.getEnd()[0]);
        newRideRequest.setEndLng(rideRequest.getEnd()[1]);
        newRideRequest.setCarClass(rideRequest.getCarClass());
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
                //deleteRideRequest.setActive(false);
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
