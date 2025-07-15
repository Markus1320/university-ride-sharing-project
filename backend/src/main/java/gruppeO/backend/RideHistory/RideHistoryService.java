package gruppeO.backend.RideHistory;


import gruppeO.backend.RideRequest.RideRequest;
import gruppeO.backend.benutzerverwaltung.*;
import org.springframework.stereotype.Service;


import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class RideHistoryService {
private final RideHistoryRepository repository;
private final UserRepository userRepository;
private final CalculateRating calculateRating;


public RideHistoryService(RideHistoryRepository repository,  UserRepository userRepository, CalculateRating calculateRating) {
    this.repository = repository;
    this.userRepository = userRepository;
    this.calculateRating = calculateRating;

}

public void saveMethod(RideRequest rideRequest) {

    RideHistory rideHistory = new RideHistory();
    //kunde
    rideHistory.setKunde(rideRequest.getKundeRQ());
    rideHistory.setBenutzernameKunde(rideRequest.getKundeRQ().getUsername());
    rideHistory.setFirstnameKunde(rideRequest.getKundeRQ().getFirstName());
    rideHistory.setLastNameKunde(rideRequest.getKundeRQ().getLastName());

    //fahrer
    rideHistory.setFahrer(rideRequest.getFahrerRQ());
    rideHistory.setBenutzernameFahrer(rideRequest.getFahrerRQ().getUsername());
    rideHistory.setFirstNameFahrer(rideRequest.getFahrerRQ().getFirstName());
    rideHistory.setLastNameFahrer(rideRequest.getFahrerRQ().getLastName());

    //andere
    rideHistory.setEndTime(LocalDateTime.now());
    rideHistory.setPrice(rideRequest.getPrice());
    rideHistory.setDuration(rideRequest.getDurationRQ());
    rideHistory.setDistance(rideRequest.getDistanceRQ());
    rideHistory.setRideRequestid(rideRequest.getId());

    //GesamtFahrten addieren
  User kunde=rideRequest.getKundeRQ();
  kunde.setTotalRides(kunde.getTotalRides() + 1);

  User fahrer=rideRequest.getFahrerRQ();
  fahrer.setTotalRides(fahrer.getTotalRides() + 1);
  fahrer.setDistanceDriver(fahrer.getDistanceDriver() +rideRequest.getDistanceRQ());

  fahrer.setTotalDriveTime(fahrer.getTotalDriveTime() + Math.round(rideRequest.getDurationRQ()));
// Umsatz addieren
    BigDecimal currentEarnings;
    if (fahrer.getTotalEarnings() != null) {
        currentEarnings = fahrer.getTotalEarnings();
    } else {
        currentEarnings = BigDecimal.ZERO;
    }

    BigDecimal ridePrice;
    if (rideRequest.getPrice() != null) {
        ridePrice = rideRequest.getPrice();
    } else {
        ridePrice = BigDecimal.ZERO;
    }

    fahrer.setTotalEarnings(currentEarnings.add(ridePrice));



    //speichern der neuen Anzahl der Gesamtfahrten+gefahrene Distanz Fahrer
  userRepository.save(kunde);
  userRepository.save(fahrer);
    //speichern

    repository.save(rideHistory);





}

    public List<RideHistoryDTO> findTrips(User user){
    List<RideHistory> trips ;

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
        dto.setKundeName(trip.getFirstnameKunde()+" "+trip.getLastNameKunde());
        dto.setBewertungKunde(trip.getBewertungKunde());

        //Fahrer
        dto.setBenutzerNameFahrer(trip.getBenutzernameFahrer());
        dto.setFahrerName(trip.getFirstNameFahrer()+" "+trip.getLastNameFahrer());
        dto.setBewertungFahrer(trip.getBewertungFahrer());

        dtos.add(dto);
    }
    return dtos;
  }


    //NEU
    public void submitRating(int rating,long id, UserDTO user){
    if(rating==0){
        return;
    }
        if(rating<1||rating>5){
            throw new IllegalArgumentException("Rating muss zwischen 1 und 5 sein");
        }

        Optional<RideHistory> exists=this.repository.findByRideRequestid(id);

        if (exists.isPresent()) {

          RideHistory trip = exists.get();

            if (user.getRole() == Role.DRIVER) {
                if(trip.getBewertungKunde()!=0){
                    throw new IllegalArgumentException("Sie haben den Kunden bereits bewertet");
                }

                trip.setBewertungKunde(rating);
                calculateRating.addRating(trip.getKunde().getId(),rating);

            }
            else {
                if(trip.getBewertungFahrer()!=0){
                    throw new IllegalArgumentException("Sie haben den Fahrer bereits bewertet");
                }
                trip.setBewertungFahrer(rating);
                calculateRating.addRating(trip.getFahrer().getId(),rating);
            }

            repository.save(trip);
        }
        else {
            throw new IllegalArgumentException("Ihre Fahrt konnte nicht gefunden werden.");
        }

    }


}
