package gruppeO.backend.RideHistory;

//import gruppeO.backend.Fahrsim.Fahrsim;
import gruppeO.backend.RideRequest.RideRequest;
import gruppeO.backend.RideRequest.RideRequestRepository;
import gruppeO.backend.benutzerverwaltung.*;
import org.springframework.stereotype.Service;


import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class RideHistoryService {
private final RideHistoryRepository repository;
private final UserRepository userRepository;
private final CalculateRating calculateRating;
private final RideRequestRepository rideRequestRepository;

public RideHistoryService(RideHistoryRepository repository,  UserRepository userRepository, CalculateRating calculateRating,RideRequestRepository rideRequestRepository) {
    this.repository = repository;
    this.userRepository = userRepository;
    this.calculateRating = calculateRating;
    this.rideRequestRepository = rideRequestRepository;
}

public void saveMethod(RideRequest rideRequest) {

    RideHistory rideHistory = new RideHistory();
    //kunde
    rideHistory.setKunde(rideRequest.getKundeRQ());
    rideHistory.setBenutzernameKunde(rideRequest.getKundeRQ().getUsername());
    rideHistory.setFirstnameKunde(rideRequest.getKundeRQ().getFirstName());
    rideHistory.setLastNameKunde(rideRequest.getKundeRQ().getLastName());
  //  rideHistory.setBewertungKunde(rideRequest.getCustomerRating());
    //fahrer
    rideHistory.setFahrer(rideRequest.getFahrerRQ());
    rideHistory.setBenutzernameFahrer(rideRequest.getFahrerRQ().getUsername());
    rideHistory.setFirstNameFahrer(rideRequest.getFahrerRQ().getFirstName());
    rideHistory.setLastNameFahrer(rideRequest.getFahrerRQ().getLastName());
  //  rideHistory.setBewertungFahrer(rideRequest.getDriverRating());
    //andere

    rideHistory.setEndTime(LocalDateTime.now());
    rideHistory.setPrice(rideRequest.getPrice());
    rideHistory.setDuration(rideRequest.getDurationRQ());
    rideHistory.setDistance(rideRequest.getDistanceRQ());
    //rideHistory.setRideRequest(rideRequest);
    rideHistory.setRideRequestid(rideRequest.getId());

    //GesamtFahrten addieren
  User kunde=rideRequest.getKundeRQ();
  kunde.setTotalRides(kunde.getTotalRides() + 1);

  User fahrer=rideRequest.getFahrerRQ();
  fahrer.setTotalRides(fahrer.getTotalRides() + 1);
  fahrer.setDistanceDriver(fahrer.getDistanceDriver() +rideRequest.getDistanceRQ());
 //speichern der neuen Anzahl der Gesamtfahrten+gefahrene Distanz Fahrer
  userRepository.save(kunde);
  userRepository.save(fahrer);
    //speichern

    repository.save(rideHistory);
    //rideRequestRepository.delete(rideRequest);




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
      //  dto.setFirstnameKunde(trip.getFirstnameKunde());
       // dto.setLastnameKunde(trip.getLastNameKunde());
        dto.setKundeName(trip.getFirstnameKunde()+" "+trip.getLastNameKunde());
        dto.setBewertungKunde(trip.getBewertungKunde());
        //Fahrer
        dto.setBenutzerNameFahrer(trip.getBenutzernameFahrer());
        //dto.setFirstnameFahrer(trip.getFirstNameFahrer());
       // dto.setLastnameFahrer(trip.getLastNameFahrer());
        dto.setFahrerName(trip.getFirstNameFahrer()+" "+trip.getLastNameFahrer());
        dto.setBewertungFahrer(trip.getBewertungFahrer());

        dtos.add(dto);
    }
    return dtos;
  }


    //NEU
    public void submitRating(int rating,long id, UserDTO user){
        if(rating<0||rating>5){
            throw new IllegalArgumentException("Rating muss zwischen 0 und 5 sein");
        }
        if(rating==0){
            throw new IllegalArgumentException("Keine Bewertung abgegeben");
        }
        Optional<RideHistory> exists=this.repository.findByRideRequestid(id);

        if (exists.isPresent()) {

          RideHistory trip = exists.get();

            if (user.getRole() == Role.DRIVER) {

                trip.setBewertungKunde(rating);
                calculateRating.addRating(trip.getKunde().getId(),rating);

            }
            else {
                trip.setBewertungFahrer(rating);
                calculateRating.addRating(trip.getKunde().getId(),rating);
            }

            repository.save(trip);
        }
        else {
            throw new IllegalArgumentException("Ihre Fahrt konnte nicht gefunden werden.");
        }

    }


}
