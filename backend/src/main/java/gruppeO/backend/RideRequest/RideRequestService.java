package gruppeO.backend.RideRequest;

import gruppeO.backend.benutzerverwaltung.User;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class RideRequestService {
    public final RideRequestRepository repository;
    public RideRequestService(RideRequestRepository repository){
        this.repository = repository;
    }

    public void createRideRequest(RideRequest rideRequest, User user){
        Optional<RideRequest> exists=this.repository.findByUserAndActive(user.getId());
        //prüfen ob bereits eine Fahranfrage exixtiert
        if(exists.isPresent()){
        throw new IllegalArgumentException("Sie haben bereits eine aktive Fahranfrage");
        } /*else if (rideRequest.getStartLng()==0.0||rideRequest.getStartLat()==0.0||rideRequest.getEndLng()==0.0||rideRequest.getEndLat()==0.0) {
            throw new IllegalArgumentException("Bitte geben Sie einen gültigen Start oder Ziel ein");
            //Prüfen ob Ziel und Start übereinstimmen
        }*/ else if(rideRequest.getStartLng() == rideRequest.getEndLng()&&rideRequest.getStartLat() == rideRequest.getEndLat()){
            throw new IllegalArgumentException("Start und Ziel sollten nicht gleich sein");
        }
        //Fahranfrage erstellen
        RideRequest newRideRequest = new RideRequest();


        newRideRequest.setStartLat(rideRequest.getStartLat());
        newRideRequest.setStartLng(rideRequest.getStartLng());
        newRideRequest.setEndLat(rideRequest.getEndLat());
        newRideRequest.setEndLng(rideRequest.getEndLng());
        newRideRequest.setCarClass(rideRequest.getCarClass());
        newRideRequest.setActive(true);
        newRideRequest.setUser(user);
        this.repository.save(newRideRequest);


    }

    // löschen
    public void deleteRideRequest( User user){
    Optional<RideRequest> exists=this.repository.findByUserAndActive(user.getId());
    if(exists.isPresent()){
        RideRequest deleteRideRequest = exists.get();
        deleteRideRequest.setActive(false);
        this.repository.save(deleteRideRequest);
    }
    }
    //aktive Fahranfrage prüfen

    public Optional<RideRequest> activeRideRequest( User user){
       return repository.findByUserAndActive(user.getId());
    }


}
