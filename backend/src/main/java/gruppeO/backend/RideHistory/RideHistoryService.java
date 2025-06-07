package gruppeO.backend.RideHistory;

//import gruppeO.backend.Fahrsim.Fahrsim;
import gruppeO.backend.RideRequest.RideRequest;
import gruppeO.backend.RideRequest.RideRequestService;
import gruppeO.backend.benutzerverwaltung.Role;
import gruppeO.backend.benutzerverwaltung.User;
import org.springframework.stereotype.Service;


import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
public class RideHistoryService {
private final RideHistoryRepository repository;

public RideHistoryService(RideHistoryRepository repository) {
    this.repository = repository;
}

public void saveMethod(RideRequest rideRequest) {

    RideHistory rideHistory = new RideHistory();
    //kunde
rideHistory.setKunde(rideRequest.getKundeRQ());
rideHistory.setBenutzernameKunde(rideRequest.getKundeRQ().getUsername());
rideHistory.setFirstnameKunde(rideRequest.getKundeRQ().getFirstName());
rideHistory.setLastNameKunde(rideRequest.getKundeRQ().getLastName());
rideHistory.setBewertungKunde(rideRequest.getCustomerRating());
    //fahrer
    rideHistory.setFahrer(rideRequest.getFahrerRQ());
    rideHistory.setBenutzernameFahrer(rideRequest.getFahrerRQ().getUsername());
    rideHistory.setFirstNameFahrer(rideRequest.getFahrerRQ().getFirstName());
    rideHistory.setLastNameFahrer(rideRequest.getFahrerRQ().getLastName());
    rideHistory.setBewertungFahrer(rideRequest.getDriverRating());
    //andere
    rideHistory.setEndTime(LocalDateTime.now());
    rideHistory.setPrice(rideRequest.getPrice());
    rideHistory.setDuration(rideRequest.getDurationRQ());
    rideHistory.setDistance(rideRequest.getDistanceRQ());

    //speichern
    repository.save(rideHistory);


}

    public List<RideHistoryDTO> findTrips(User user){
    List<RideHistory> trips = new ArrayList<>();

        if(user.getRole()==Role.DRIVER){
           trips=repository.findAllByFahrer_Id(user.getId());
        }else
            trips=repository.findAllByKunde_Id(user.getId());
    List<RideHistoryDTO> dtos = new ArrayList<>();
    for (RideHistory trip : trips){
        RideHistoryDTO dto = new RideHistoryDTO();
        dto.setId(trip.getId());
        dto.setDistance(trip.getDistance());
        dto.setDuration(trip.getDuration());
        dto.setPrice(trip.getPrice());
        dto.setEndtime(trip.getEndTime());
       //Kunde
        dto.setBenutzernameKunde(trip.getBenutzernameKunde());
        dto.setFirstnameKunde(trip.getFirstnameKunde());
        dto.setLastnameKunde(trip.getLastNameKunde());
        dto.setBewertungKunde(trip.getBewertungKunde());
        //Fahrer
        dto.setBenutzerNameFahrer(trip.getBenutzernameFahrer());
        dto.setFirstnameFahrer(trip.getFirstNameFahrer());
        dto.setLastnameFahrer(trip.getLastNameFahrer());
        dto.setBewertungFahrer(trip.getBewertungFahrer());

        dtos.add(dto);
    }
    return dtos;
  }





}
