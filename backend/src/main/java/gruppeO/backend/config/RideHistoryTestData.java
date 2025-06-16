package gruppeO.backend.config;

import gruppeO.backend.RideHistory.RideHistory;
import gruppeO.backend.RideHistory.RideHistoryRepository;
import gruppeO.backend.RideHistory.RideHistoryService;
import gruppeO.backend.RideRequest.RideRequest;
import gruppeO.backend.RideRequest.RideRequestRepository;
import gruppeO.backend.RideRequest.RideRequestStatus;
import gruppeO.backend.benutzerverwaltung.*;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Component
public class RideHistoryTestData {

    private final RideHistoryService rideHistoryService;
    private final UserRepository userRepository;
    private final RideHistoryRepository rideHistoryRepository;
    private final CalculateRating calculateRating;
    private final BewertungRepository bewertungRepository;
    private final RideRequestRepository rideRequestRepository;


    public RideHistoryTestData(RideHistoryService rideHistoryService, UserRepository userRepository, RideHistoryRepository rideHistoryRepository, CalculateRating calculateRating, BewertungRepository bewertungRepository, RideRequestRepository rideRequestRepository) {
        this.rideHistoryService = rideHistoryService;
        this.userRepository = userRepository;
        this.rideHistoryRepository = rideHistoryRepository;
        this.calculateRating = calculateRating;
        this.bewertungRepository = bewertungRepository;
        this.rideRequestRepository = rideRequestRepository;
    }

    public void createTestData() throws Exception {
        if (!rideHistoryRepository.findAll().isEmpty()) {
            System.out.println(" Daten schon vorhanden, insert wird übersprungen.");
            return;
        }

        User kunde = userRepository.findById(1).orElseThrow();
        User fahrer = userRepository.findById(6).orElseThrow();
        User kundeT = userRepository.findById(2).orElseThrow();
/*
        RideRequest req1 = new RideRequest();
        req1.setKundeRQ(kunde);
        req1.setFahrerRQ(fahrer);
        req1.setDistanceRQ(12.3 * 1000);
        req1.setDurationRQ(25.0 * 60);
        req1.setCustomerRating(5);
        req1.setDriverRating(4);
        req1.setPrice(BigDecimal.valueOf(10.00));
        req1.setStatus(RideRequestStatus.BEENDET);
        req1.setActive(true);
        req1.setCreatedDateTime(LocalDateTime.now());
        */


        RideHistory history = new RideHistory();
        history.setFahrer(fahrer);
        history.setBenutzernameFahrer(fahrer.getUsername());
        history.setFirstNameFahrer(fahrer.getFirstName());
        history.setLastNameFahrer(fahrer.getLastName());
        history.setKunde(kunde);
        history.setBenutzernameKunde(kunde.getUsername());
        history.setFirstnameKunde(kunde.getFirstName());
        history.setLastNameKunde(kunde.getLastName());
        history.setDistance(12.3*1000);
        history.setDuration(25.0*60);
        history.setBewertungKunde(3);
        history.setBewertungFahrer(4);
        history.setPrice(BigDecimal.valueOf(10.00));
        history.setEndTime(LocalDateTime.of(2025,9,13,12,9));
        rideHistoryRepository.save(history);



/*
        RideRequest req2 = new RideRequest();
        req2.setKundeRQ(kunde);
        req2.setFahrerRQ(fahrer);
        req2.setDistanceRQ(2.3 * 1000);
        req2.setDurationRQ(5.0 * 60);
        req2.setCustomerRating(0);
        req2.setDriverRating(2);
        req2.setPrice(BigDecimal.valueOf(23.00));

 */
       RideHistory history2 = new RideHistory();
        history2.setFahrer(fahrer);
        history2.setBenutzernameFahrer(fahrer.getUsername());
        history2.setFirstNameFahrer(fahrer.getFirstName());
        history2.setLastNameFahrer(fahrer.getLastName());
        history2.setKunde(kunde);
        history2.setBenutzernameKunde(kunde.getUsername());
        history2.setFirstnameKunde(kunde.getFirstName());
        history2.setLastNameKunde(kunde.getLastName());
        history2.setDistance(22.3*1000);
        history2.setDuration(5.0*60);
        history2.setBewertungKunde(4);
        history2.setBewertungFahrer(5);
        history2.setPrice(BigDecimal.valueOf(80.00));
        history2.setEndTime(LocalDateTime.of(2025,6,5,11,30));
        rideHistoryRepository.save(history2);


        /*
        RideRequest req3 = new RideRequest();
        req3.setKundeRQ(kunde);
        req3.setFahrerRQ(fahrer);
        req3.setDistanceRQ(9.78 * 1000);
        req3.setDurationRQ(36.0 * 60);
        req3.setCustomerRating(1);
        req3.setDriverRating(4);
        req3.setPrice(BigDecimal.valueOf(32.00));

         */
        RideHistory history3 = new RideHistory();
        history3.setFahrer(fahrer);
        history3.setBenutzernameFahrer(fahrer.getUsername());
        history3.setFirstNameFahrer(fahrer.getFirstName());
        history3.setLastNameFahrer(fahrer.getLastName());
        history3.setKunde(kunde);
        history3.setBenutzernameKunde(kunde.getUsername());
        history3.setFirstnameKunde(kunde.getFirstName());
        history3.setLastNameKunde(kunde.getLastName());
        history3.setDistance(9.78*1000);
        history3.setDuration(36.0*60);
        history3.setBewertungKunde(1);
        history3.setBewertungFahrer(2);
        history3.setPrice(BigDecimal.valueOf(55.00));
        history3.setEndTime(LocalDateTime.of(2025,4,3,22,59));
        rideHistoryRepository.save(history3);

        /*RideRequest req4 = new RideRequest();
        req4.setKundeRQ(kundeT);
        req4.setFahrerRQ(fahrer);
        req4.setDistanceRQ(9.78 * 1000);
        req4.setDurationRQ(36.0 * 60);
        req4.setCustomerRating(1);
        req4.setDriverRating(4);
        req4.setPrice(BigDecimal.valueOf(32.00));

         */

        RideHistory history4 = new RideHistory();
        history4.setFahrer(fahrer);
        history4.setBenutzernameFahrer(fahrer.getUsername());
        history4.setFirstNameFahrer(fahrer.getFirstName());
        history4.setLastNameFahrer(fahrer.getLastName());
        history4.setKunde(kundeT);
        history4.setBenutzernameKunde(kundeT.getUsername());
        history4.setFirstnameKunde(kundeT.getFirstName());
        history4.setLastNameKunde(kundeT.getLastName());
        history4.setDistance(6.20*1000);
        history4.setDuration(33.0*60);
        history4.setBewertungKunde(5);
        history4.setBewertungFahrer(4);
        history4.setPrice(BigDecimal.valueOf(28.00));
        history4.setEndTime(LocalDateTime.of(2025,6,1,9,3));
        rideHistoryRepository.save(history4);

        Bewertung eins=new Bewertung();
        eins.setKunde(fahrer);
        eins.setWert(2);
       // bewertungRepository.save(eins);
        Bewertung eins2=new Bewertung();
        eins2.setKunde(fahrer);
        eins2.setWert(1);
       // bewertungRepository.save(eins2);

        System.out.println("Testdaten werden gespeichert...");
      // rideHistoryService.saveMethod(req1);
       // rideRequestRepository.save(req1);

       //rideHistoryService.saveMethod(req2);
     //  rideHistoryService.saveMethod(req3);
      //  rideHistoryService.saveMethod(req4);
        System.out.println("Testdaten gespeichert!");
    }

    public void Bewertungtest(){
        User kunde = userRepository.findById(1).orElseThrow();
        Bewertung eins=new Bewertung();
        eins.setKunde(kunde);
        eins.setWert(2);
       // bewertungRepository.save(eins);
        Bewertung eins2=new Bewertung();
        eins2.setKunde(kunde);
        eins2.setWert(1);
       // bewertungRepository.save(eins2);
        System.out.println("Testdaten gespeichert!");

    }





}