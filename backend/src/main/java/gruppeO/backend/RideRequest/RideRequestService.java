package gruppeO.backend.RideRequest;

import gruppeO.backend.Account.Account;
//import gruppeO.backend.TripPlanning.TripPlanningService;
import gruppeO.backend.Account.AccountService;
import gruppeO.backend.RideHistory.RideHistoryService;
import gruppeO.backend.benutzerverwaltung.CalculateRating;
import gruppeO.backend.benutzerverwaltung.Role;
import gruppeO.backend.benutzerverwaltung.User;
import gruppeO.backend.benutzerverwaltung.UserDTO;
import gruppeO.backend.benutzerverwaltung.UserRepository;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;

import org.springframework.context.annotation.Lazy;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class RideRequestService {
    private final RideRequestRepository repository;
    private final RideHistoryService rideHistoryService;
    private final AccountService accountService;
    private final UserRepository userRepository;
    private final CalculateRating calculateRating;
    private final SimpMessagingTemplate simpMessagingTemplate;


    public RideRequestService(RideRequestRepository repository,@Lazy RideHistoryService rideHistoryService, AccountService accountService, CalculateRating calculateRating, UserRepository userRepository, SimpMessagingTemplate simpMessagingTemplate){
    //TripPlanningService tripPlanningService
        this.repository = repository;
        this.rideHistoryService = rideHistoryService;
        this.accountService = accountService;
        this.userRepository = userRepository;
        this.calculateRating = calculateRating;
        this.simpMessagingTemplate = simpMessagingTemplate;
    }

    public void createRideRequest(RideRequestDTO rideRequest, User user) {

        //Methodenaufruf der die Eingaben überprüft
        validateRideRequest(rideRequest);
        //Check if temp Riderequest is available and then update its status
        Optional<RideRequest> OptTempRideRequest = this.repository.findByUserId(user.getId());
        if (OptTempRideRequest.isPresent()) {
            RideRequest tempRideRequest = OptTempRideRequest.get();
            if (tempRideRequest.getStatus() == RideRequestStatus.UNAKTIV) {
                tempRideRequest.setStatus(RideRequestStatus.AKTIV);
                tempRideRequest.setActive(true);
                tempRideRequest.setCarClass(rideRequest.getCarClassDTO());
                tempRideRequest.setCreatedDateTime(LocalDateTime.now());

                System.out.println("Distance: " + tempRideRequest.getDistanceRQ());
                BigDecimal price=(calculatePrice(rideRequest, tempRideRequest.getDistanceRQ()));
                tempRideRequest.setPrice(price);
                Account kundenAccount = user.getAccount();
                System.out.println(price);
                System.out.println(kundenAccount.getBalance());
                if (price.compareTo(kundenAccount.getBalance()) == 1) {
                    throw new validateRideRequestException("Sie haben nicht genug Guthaben!");
                }

                this.repository.save(tempRideRequest);
                // Sendet notification an alle Fahrer
                simpMessagingTemplate.convertAndSend("/topic/driver", "NEW-RIDEREQUEST");
                return;
            }
            else {
                throw new validateRideRequestException("Sie haben bereits eine aktive Fahranfrage");
            }
        }
        
        Optional<RideRequest> exists = this.repository.findByUserAndActive(user.getId());
        //Rolle überprüfen
        if (user.getRole() == Role.DRIVER) {
            throw new validateRideRequestException("Fahrer dürfen keine Fahranfrage stellen");
        }
        //prüfen ob bereits eine Fahranfrage exixtiert
        if (exists.isPresent()) {
            throw new validateRideRequestException("Sie haben bereits eine aktive Fahranfrage");
        }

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
        newRideRequest.setCreatedDateTime(LocalDateTime.now());
        // RouteService routeService = new RouteService();
        // newRideRequest.setDurationRQ(routeService.getRoute(rideRequest.getStartDTO(),rideRequest.getEndDTO()).getDuration());
        // newRideRequest.setDistanceRQ(routeService.getRoute(rideRequest.getStartDTO(),rideRequest.getEndDTO()).getDistance());

       // BigDecimal price=(calculatePrice(rideRequest,routeService.getRoute(rideRequest.getStartDTO(),rideRequest.getEndDTO()).getDistance()));
        // newRideRequest.setPrice(price);
        //Fahrplanung

  /*
        newRideRequest.setPrice(rideRequest.getPriceDTO());
        newRideRequest.setDistance(rideRequest.getDistanceDTO());
        newRideRequest.getDuration(rideRequest.getDurationDTO());
        */


        //specihern der Fahranfrage
        this.repository.save(newRideRequest);
        // Sendet notification an alle Fahrer
        simpMessagingTemplate.convertAndSend("/topic/driver", "NEW-RIDEREQUEST");

        //tripPlanningService.savePlanTrip(newRideRequest);


    }
    
    public RideRequest createOrUpdateTemporaryRideRequest(RouteInfo routeInfo, long userId) {

        RideRequest rideRequest;
        Optional<RideRequest> OptRideRequest = repository.findByUserId(userId);
        if (OptRideRequest.isEmpty()) {
            rideRequest = new RideRequest();
            User user = userRepository.findById(userId).orElseThrow();

            if (user.getRole() == Role.DRIVER) {
                throw new validateRideRequestException("Fahrer dürfen keine Fahranfrage stellen");
             }

            rideRequest.setKundeRQ(user);
        }
        else {
            rideRequest = OptRideRequest.get();
        }

        double[][] routeCoords = routeInfo.getRouteCoords();
        rideRequest.setRouteGeoJson(routeInfo.getRouteGeoJson());
        rideRequest.setStartLat(routeCoords[0][1]);
        rideRequest.setStartLng(routeCoords[0][0]);
        rideRequest.setEndLat(routeCoords[routeCoords.length - 1][1]);
        rideRequest.setEndLng(routeCoords[routeCoords.length - 1][0]);
        rideRequest.setRouteCoords(routeCoords);

        rideRequest.setDistanceRQ(routeInfo.getDistance());
        rideRequest.setDurationRQ(routeInfo.getDuration());

        rideRequest.setStatus(RideRequestStatus.UNAKTIV);

        repository.save(rideRequest);
        return rideRequest;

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
    //NEU preis berechenen
    public BigDecimal calculatePrice(RideRequestDTO rideRequest,double distance){
        double rate=0;
        switch(rideRequest.getCarClassDTO()){
            case SMALL:
                rate=1.0;
                break;
            case MEDIUM:
                rate=2.0;
                break;
            case DELUXE:
                rate=10.0;
        }
        return BigDecimal.valueOf(rate*distance / 1000).setScale(2, RoundingMode.HALF_UP);
    }
  /*  //NEU
public void submitRating( int rating,UserDTO user){
        if(rating<0||rating>5){
            throw new IllegalArgumentException("Rating muss zwischen 0 und 5 sein");
        }
        Optional<RideRequest>exists;
        if(user.getRole()==Role.DRIVER){
            exists=this.repository.findByUserAndActiveDriver(user.getId());
        }else {

            exists = this.repository.findByUserAndActive(user.getId());
        }

        if (exists.isPresent()) {

            RideRequest rideRequest = exists.get();

            if (user.getRole() == Role.DRIVER) {

                rideRequest.setCustomerRating(rating);
                calculateRating.addRating(rideRequest.getKundeRQ().getId(),rating);

            }
            else {
                rideRequest.setDriverRating(rating);
                calculateRating.addRating(rideRequest.getFahrerRQ().getId(),rating);
            }

            repository.save(rideRequest);
        }
        else {
            throw new IllegalArgumentException("Ihre Fahranfrages konnte nicht gefunden werden.");
        }

}'*/
//NEU bezahlen
//public void pay(RideRequest rideRequest){
    public void pay(long id){
      Optional < RideRequest> rideRequest = this.repository.findById(id);
      if(rideRequest.isPresent()) {
          RideRequest toPayRideRequest = rideRequest.get();
            accountService.transfer(toPayRideRequest.getKundeRQ().getId(),toPayRideRequest.getFahrerRQ().getId(),toPayRideRequest.getPrice());
            // Aus irgendeinen Grund speichert der Server den Transfer sonst nicht.
      }
     else
         throw new IllegalArgumentException("Die Fahranfrage wurde nicht gefunden");

}
//NEU beenden
public void endDrive(UserDTO user ){

        Optional<RideRequest> exists = this.repository.findByUserAndActive(user.getId());
        if (exists.isPresent()) {
            RideRequest rideRequest = exists.get();
           if (rideRequest.getStatus() == RideRequestStatus.BEENDET) {
                rideHistoryService.saveMethod(rideRequest);
                repository.delete(rideRequest);

            }
        }
        else{
            throw new IllegalArgumentException("Fahranfrage nicht gefunden");
        }
}

public void endDrive(RideRequest rideRequest) {

    if (rideRequest.getStatus() == RideRequestStatus.BEENDET) {
        rideHistoryService.saveMethod(rideRequest);
        repository.delete(rideRequest);
    }
}

public void pay(RideRequest rideRequest) {

    accountService.transfer(rideRequest.getKundeRQ().getId(),rideRequest.getFahrerRQ().getId(), rideRequest.getPrice());

}

    //aktive Fahranfrage prüfen

    public RideRequestDTO activeRideRequest(UserDTO user) {
        Optional<RideRequest> exists;         
        exists = (user.getRole() == Role.CUSTOMER)
            ? repository.findByUserAndActive(user.getId())
            : repository.findByUserAndActiveDriver(user.getId());
        if (exists.isPresent()) {
            RideRequest activeRideRequest = exists.get();
            RideRequestDTO activeRideRequestDTO =
                    new RideRequestDTO(
                            activeRideRequest.getId(),
                    new double[]{activeRideRequest.getStartLng(), activeRideRequest.getStartLat()},
                    new double[]{activeRideRequest.getEndLng(), activeRideRequest.getEndLat()},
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
            // Sendet notification an alle Fahrer
            simpMessagingTemplate.convertAndSend("/topic/driver", "RIDEREQUEST-DELETED");

        } else {
            throw new IllegalStateException("Keine aktive Fahranfrage vorhanden.");//neu
        }
    }
    public Optional<RideRequest> getById(Long id) {
        return repository.findById(id);
    }

    //Alle Fahranfragen ausgeben
    public List<RideRequest> findAll() { return repository.findAll(); }

    //Nur aktive Fahranfragen als DTO ausgeben
    public List<RideRequestDTO> getAllRideRequestDTO() {
        List<RideRequestDTO> dtos = new ArrayList<>();
        List<RideRequest> rideRequests = repository.findAll();


        for (RideRequest ride : rideRequests) {
            if (ride.getStatus() == RideRequestStatus.AKTIV) {
                RideRequestDTO dto = new RideRequestDTO();

                User kunde = ride.getKundeRQ();

                dto.setId(ride.getId());
                dto.setCreatedDateTimeDTO(ride.getCreatedDateTime());
                dto.setUserDTO(new UserDTO(ride.getKundeRQ()));
                dto.setCustomerRatingDTO(kunde.getRating());
                dto.setCarClassDTO(ride.getCarClass());
                dto.setStartDTO(new double[]{ride.getStartLng(), ride.getStartLat()});
                dto.setEndDTO(new double[]{ride.getEndLng(), ride.getEndLat()});
                dto.setStatus(ride.getStatus());
                dtos.add(dto);
            }
        }

        return dtos;
    }

}
