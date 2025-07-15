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
import java.util.List;

@Component
public class RideHistoryTestData {

    private final RideHistoryService rideHistoryService;
    private final UserRepository userRepository;
    private final RideHistoryRepository rideHistoryRepository;
    private final CalculateRating calculateRating;
    private final BewertungRepository bewertungRepository;
    private final RideRequestRepository rideRequestRepository;

    public RideHistoryTestData(RideHistoryService rideHistoryService, UserRepository userRepository,
            RideHistoryRepository rideHistoryRepository, CalculateRating calculateRating,
            BewertungRepository bewertungRepository, RideRequestRepository rideRequestRepository) {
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
        User kunde2 = userRepository.findById(3).orElseThrow();
        User kunde3 = userRepository.findById(4).orElseThrow();
        User kunde4 = userRepository.findById(5).orElseThrow();
        User fahrerL= userRepository.findById(7).orElseThrow();
        User fahrerM= userRepository.findById(8).orElseThrow();
        User fahrerB= userRepository.findById(9).orElseThrow();



        RideHistory history = new RideHistory();
        history.setFahrer(fahrer);
        history.setBenutzernameFahrer(fahrer.getUsername());
        history.setFirstNameFahrer(fahrer.getFirstName());
        history.setLastNameFahrer(fahrer.getLastName());
        history.setKunde(kunde);
        history.setBenutzernameKunde(kunde.getUsername());
        history.setFirstnameKunde(kunde.getFirstName());
        history.setLastNameKunde(kunde.getLastName());
        history.setDistance(12.3 * 1000);
        history.setDuration(25.0 * 60);
        history.setBewertungKunde(3);
        history.setBewertungFahrer(4);
        history.setPrice(BigDecimal.valueOf(10.00));
        history.setEndTime(LocalDateTime.of(2025, 9, 13, 12, 9));
        rideHistoryRepository.save(history);

        /*
         * RideRequest req2 = new RideRequest();
         * req2.setKundeRQ(kunde);
         * req2.setFahrerRQ(fahrer);
         * req2.setDistanceRQ(2.3 * 1000);
         * req2.setDurationRQ(5.0 * 60);
         * req2.setCustomerRating(0);
         * req2.setDriverRating(2);
         * req2.setPrice(BigDecimal.valueOf(23.00));
         * 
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
        history2.setDistance(22.3 * 1000);
        history2.setDuration(5.0 * 60);
        history2.setBewertungKunde(4);
        history2.setBewertungFahrer(5);
        history2.setPrice(BigDecimal.valueOf(80.00));
        history2.setEndTime(LocalDateTime.of(2025, 6, 5, 11, 30));
        rideHistoryRepository.save(history2);

        /*
         * RideRequest req3 = new RideRequest();
         * req3.setKundeRQ(kunde);
         * req3.setFahrerRQ(fahrer);
         * req3.setDistanceRQ(9.78 * 1000);
         * req3.setDurationRQ(36.0 * 60);
         * req3.setCustomerRating(1);
         * req3.setDriverRating(4);
         * req3.setPrice(BigDecimal.valueOf(32.00));
         * 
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
        history3.setDistance(9.78 * 1000);
        history3.setDuration(36.0 * 60);
        history3.setBewertungKunde(1);
        history3.setBewertungFahrer(2);
        history3.setPrice(BigDecimal.valueOf(55.00));
        history3.setEndTime(LocalDateTime.of(2025, 4, 3, 22, 59));
        rideHistoryRepository.save(history3);

        /*
         * RideRequest req4 = new RideRequest();
         * req4.setKundeRQ(kundeT);
         * req4.setFahrerRQ(fahrer);
         * req4.setDistanceRQ(9.78 * 1000);
         * req4.setDurationRQ(36.0 * 60);
         * req4.setCustomerRating(1);
         * req4.setDriverRating(4);
         * req4.setPrice(BigDecimal.valueOf(32.00));
         * 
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
        history4.setDistance(6.20 * 1000);
        history4.setDuration(33.0 * 60);
        history4.setBewertungKunde(5);
        history4.setBewertungFahrer(4);
        history4.setPrice(BigDecimal.valueOf(28.00));
        history4.setEndTime(LocalDateTime.of(2025, 6, 1, 9, 3));
        rideHistoryRepository.save(history4);

        RideHistory history5 = new RideHistory();
        history5.setFahrer(fahrer);
        history5.setBenutzernameFahrer(fahrer.getUsername());
        history5.setFirstNameFahrer(fahrer.getFirstName());
        history5.setLastNameFahrer(fahrer.getLastName());
        history5.setKunde(kunde2);
        history5.setBenutzernameKunde(kunde2.getUsername());
        history5.setFirstnameKunde(kunde2.getFirstName());
        history5.setLastNameKunde(kunde2.getLastName());
        history5.setDistance(2.20 * 1000);
        history5.setDuration(10.0 * 60);
        history5.setBewertungKunde(4);
        history5.setBewertungFahrer(4);
        history5.setPrice(BigDecimal.valueOf(15.00));
        history5.setEndTime(LocalDateTime.of(2025, 1, 6, 11, 3));
        rideHistoryRepository.save(history5);

        RideHistory history6 = new RideHistory();
        history6.setFahrer(fahrer);
        history6.setBenutzernameFahrer(fahrer.getUsername());
        history6.setFirstNameFahrer(fahrer.getFirstName());
        history6.setLastNameFahrer(fahrer.getLastName());
        history6.setKunde(kunde4);
        history6.setBenutzernameKunde(kunde4.getUsername());
        history6.setFirstnameKunde(kunde4.getFirstName());
        history6.setLastNameKunde(kunde4.getLastName());
        history6.setDistance(54.0 * 1000);
        history6.setDuration(76.0 * 60);
        history6.setBewertungKunde(3);
        history6.setBewertungFahrer(3);
        history6.setPrice(BigDecimal.valueOf(132.25));
        history6.setEndTime(LocalDateTime.of(2025, 2, 10, 15, 33));
        rideHistoryRepository.save(history6);

        RideHistory history7 = new RideHistory();
        history7.setFahrer(fahrer);
        history7.setBenutzernameFahrer(fahrer.getUsername());
        history7.setFirstNameFahrer(fahrer.getFirstName());
        history7.setLastNameFahrer(fahrer.getLastName());
        history7.setKunde(kunde3);
        history7.setBenutzernameKunde(kunde3.getUsername());
        history7.setFirstnameKunde(kunde3.getFirstName());
        history7.setLastNameKunde(kunde3.getLastName());
        history7.setDistance(43.0 * 1000);
        history7.setDuration(45.54 * 60);
        history7.setBewertungKunde(3);
        history7.setBewertungFahrer(4);
        history7.setPrice(BigDecimal.valueOf(47.66));
        history7.setEndTime(LocalDateTime.of(2025, 8, 19, 19, 22));
        rideHistoryRepository.save(history7);

        RideHistory history8 = new RideHistory();
        history8.setFahrer(fahrer);
        history8.setBenutzernameFahrer(fahrer.getUsername());
        history8.setFirstNameFahrer(fahrer.getFirstName());
        history8.setLastNameFahrer(fahrer.getLastName());
        history8.setKunde(kunde3);
        history8.setBenutzernameKunde(kunde3.getUsername());
        history8.setFirstnameKunde(kunde3.getFirstName());
        history8.setLastNameKunde(kunde3.getLastName());
        history8.setDistance(33.40 * 1000);
        history8.setDuration(55.40 * 60);
        history8.setBewertungKunde(5);
        history8.setBewertungFahrer(4);
        history8.setPrice(BigDecimal.valueOf(60.00));
        history8.setEndTime(LocalDateTime.of(2025, 5, 30, 17, 57));
        rideHistoryRepository.save(history8);

        RideHistory history9 = new RideHistory();
        history9.setFahrer(fahrer);
        history9.setBenutzernameFahrer(fahrer.getUsername());
        history9.setFirstNameFahrer(fahrer.getFirstName());
        history9.setLastNameFahrer(fahrer.getLastName());
        history9.setKunde(kunde);
        history9.setBenutzernameKunde(kunde.getUsername());
        history9.setFirstnameKunde(kunde.getFirstName());
        history9.setLastNameKunde(kunde.getLastName());
        history9.setDistance(4.20 * 1000);
        history9.setDuration(10.0 * 60);
        history9.setBewertungKunde(5);
        history9.setBewertungFahrer(4);
        history9.setPrice(BigDecimal.valueOf(13.65));
        history9.setEndTime(LocalDateTime.of(2025, 3, 22, 12, 53));
        rideHistoryRepository.save(history9);

        RideHistory history10 = new RideHistory();
        history10.setFahrer(fahrer);
        history10.setBenutzernameFahrer(fahrer.getUsername());
        history10.setFirstNameFahrer(fahrer.getFirstName());
        history10.setLastNameFahrer(fahrer.getLastName());
        history10.setKunde(kunde2);
        history10.setBenutzernameKunde(kunde2.getUsername());
        history10.setFirstnameKunde(kunde2.getFirstName());
        history10.setLastNameKunde(kunde2.getLastName());
        history10.setDistance(3.50 * 1000);
        history10.setDuration(20.0 * 60);
        history10.setBewertungKunde(4);
        history10.setBewertungFahrer(4);
        history10.setPrice(BigDecimal.valueOf(18.00));
        history10.setEndTime(LocalDateTime.of(2025, 10, 28, 8, 45));
        rideHistoryRepository.save(history10);

        RideHistory history11 = new RideHistory();
        history11.setFahrer(fahrer);
        history11.setBenutzernameFahrer(fahrer.getUsername());
        history11.setFirstNameFahrer(fahrer.getFirstName());
        history11.setLastNameFahrer(fahrer.getLastName());
        history11.setKunde(kunde);
        history11.setBenutzernameKunde(kunde.getUsername());
        history11.setFirstnameKunde(kunde.getFirstName());
        history11.setLastNameKunde(kunde.getLastName());
        history11.setDistance(7.30 * 1000);
        history11.setDuration(29.0 * 60);
        history11.setBewertungKunde(5);
        history11.setBewertungFahrer(4);
        history11.setPrice(BigDecimal.valueOf(35.00));
        history11.setEndTime(LocalDateTime.of(2025, 7, 23, 23, 5));
        rideHistoryRepository.save(history11);

        RideHistory history12 = new RideHistory();
        history12.setFahrer(fahrer);
        history12.setBenutzernameFahrer(fahrer.getUsername());
        history12.setFirstNameFahrer(fahrer.getFirstName());
        history12.setLastNameFahrer(fahrer.getLastName());
        history12.setKunde(kunde2);
        history12.setBenutzernameKunde(kunde2.getUsername());
        history12.setFirstnameKunde(kunde2.getFirstName());
        history12.setLastNameKunde(kunde2.getLastName());
        history12.setDistance(10.4 * 1000);
        history12.setDuration(34.5 * 60);
        history12.setBewertungKunde(4);
        history12.setBewertungFahrer(5);
        history12.setPrice(BigDecimal.valueOf(33.50));
        history12.setEndTime(LocalDateTime.of(2025, 12, 31, 3, 36));
        rideHistoryRepository.save(history12);

        RideHistory history13 = new RideHistory();
        history13.setFahrer(fahrer);
        history13.setBenutzernameFahrer(fahrer.getUsername());
        history13.setFirstNameFahrer(fahrer.getFirstName());
        history13.setLastNameFahrer(fahrer.getLastName());
        history13.setKunde(kundeT);
        history13.setBenutzernameKunde(kundeT.getUsername());
        history13.setFirstnameKunde(kundeT.getFirstName());
        history13.setLastNameKunde(kundeT.getLastName());
        history13.setDistance(6.20 * 1000);
        history13.setDuration(33.0 * 60);
        history13.setBewertungKunde(5);
        history13.setBewertungFahrer(4);
        history13.setPrice(BigDecimal.valueOf(33.00));
        history13.setEndTime(LocalDateTime.of(2025, 11, 11, 5, 0));
        rideHistoryRepository.save(history13);

        RideHistory history14 = new RideHistory();
        history14.setFahrer(fahrer);
        history14.setBenutzernameFahrer(fahrer.getUsername());
        history14.setFirstNameFahrer(fahrer.getFirstName());
        history14.setLastNameFahrer(fahrer.getLastName());
        history14.setKunde(kunde2);
        history14.setBenutzernameKunde(kunde2.getUsername());
        history14.setFirstnameKunde(kunde2.getFirstName());
        history14.setLastNameKunde(kunde2.getLastName());
        history14.setDistance(28.5 * 1000);
        history14.setDuration(19.4 * 60);
        history14.setBewertungKunde(4);
        history14.setBewertungFahrer(4);
        history14.setPrice(BigDecimal.valueOf(19.40));
        history14.setEndTime(LocalDateTime.of(2025, 4, 28, 6, 30));
        rideHistoryRepository.save(history14);

        RideHistory history15 = new RideHistory();
        history15.setFahrer(fahrer);
        history15.setBenutzernameFahrer(fahrer.getUsername());
        history15.setFirstNameFahrer(fahrer.getFirstName());
        history15.setLastNameFahrer(fahrer.getLastName());
        history15.setKunde(kundeT);
        history15.setBenutzernameKunde(kundeT.getUsername());
        history15.setFirstnameKunde(kundeT.getFirstName());
        history15.setLastNameKunde(kundeT.getLastName());
        history15.setDistance(32.6 * 1000);
        history15.setDuration(25.3 * 60);
        history15.setBewertungKunde(2);
        history15.setBewertungFahrer(3);
        history15.setPrice(BigDecimal.valueOf(25.00));
        history15.setEndTime(LocalDateTime.of(2025, 2, 5, 22, 30));
        rideHistoryRepository.save(history15);

        RideHistory history16 = new RideHistory();
        history16.setFahrer(fahrer);
        history16.setBenutzernameFahrer(fahrer.getUsername());
        history16.setFirstNameFahrer(fahrer.getFirstName());
        history16.setLastNameFahrer(fahrer.getLastName());
        history16.setKunde(kunde4);
        history16.setBenutzernameKunde(kunde4.getUsername());
        history16.setFirstnameKunde(kunde4.getFirstName());
        history16.setLastNameKunde(kunde4.getLastName());
        history16.setDistance(57.9 * 1000);
        history16.setDuration(40.0 * 60);
        history16.setBewertungKunde(4);
        history16.setBewertungFahrer(5);
        history16.setPrice(BigDecimal.valueOf(40.00));
        history16.setEndTime(LocalDateTime.of(2025, 12, 24, 14, 0));
        rideHistoryRepository.save(history16);

        RideHistory history17 = new RideHistory();
        history17.setFahrer(fahrer);
        history17.setBenutzernameFahrer(fahrer.getUsername());
        history17.setFirstNameFahrer(fahrer.getFirstName());
        history17.setLastNameFahrer(fahrer.getLastName());
        history17.setKunde(kunde4);
        history17.setBenutzernameKunde(kunde4.getUsername());
        history17.setFirstnameKunde(kunde4.getFirstName());
        history17.setLastNameKunde(kunde4.getLastName());
        history17.setDistance(65.4 * 1000);
        history17.setDuration(40.0 * 60);
        history17.setBewertungKunde(4);
        history17.setBewertungFahrer(4);
        history17.setPrice(BigDecimal.valueOf(40.00));
        history17.setEndTime(LocalDateTime.of(2025, 6, 30, 22, 49));
        rideHistoryRepository.save(history17);

        RideHistory history18 = new RideHistory();
        history18.setFahrer(fahrer);
        history18.setBenutzernameFahrer(fahrer.getUsername());
        history18.setFirstNameFahrer(fahrer.getFirstName());
        history18.setLastNameFahrer(fahrer.getLastName());
        history18.setKunde(kunde3);
        history18.setBenutzernameKunde(kunde3.getUsername());
        history18.setFirstnameKunde(kunde3.getFirstName());
        history18.setLastNameKunde(kunde3.getLastName());
        history18.setDistance(50.3 * 1000);
        history18.setDuration(50.0 * 60);
        history18.setBewertungKunde(3);
        history18.setBewertungFahrer(3);
        history18.setPrice(BigDecimal.valueOf(50.00));
        history18.setEndTime(LocalDateTime.of(2025, 9, 20, 10, 9));
        rideHistoryRepository.save(history18);


        //RideHistory Lana
        RideHistory history19 = new RideHistory();
        history19.setFahrer(fahrerL);
        history19.setBenutzernameFahrer(fahrerL.getUsername());
        history19.setFirstNameFahrer(fahrerL.getFirstName());
        history19.setLastNameFahrer(fahrerL.getLastName());
        history19.setKunde(kunde3);
        history19.setBenutzernameKunde(kunde3.getUsername());
        history19.setFirstnameKunde(kunde3.getFirstName());
        history19.setLastNameKunde(kunde3.getLastName());
        history19.setDistance(5.3 * 1000);
        history19.setDuration(89.0 * 60);
        history19.setBewertungKunde(0);
        history19.setBewertungFahrer(3);
        history19.setPrice(BigDecimal.valueOf(50.00));
        history19.setEndTime(LocalDateTime.of(2025, 7, 20, 10, 9));
        rideHistoryRepository.save(history19);

        RideHistory history20 = new RideHistory();
        history20.setFahrer(fahrerL);
        history20.setBenutzernameFahrer(fahrerL.getUsername());
        history20.setFirstNameFahrer(fahrerL.getFirstName());
        history20.setLastNameFahrer(fahrerL.getLastName());
        history20.setKunde(kunde3);
        history20.setBenutzernameKunde(kunde3.getUsername());
        history20.setFirstnameKunde(kunde3.getFirstName());
        history20.setLastNameKunde(kunde3.getLastName());
        history20.setDistance(188.9 * 1000);
        history20.setDuration(56.0 * 60);
        history20.setBewertungKunde(0);
        history20.setBewertungFahrer(3);
        history20.setPrice(BigDecimal.valueOf(75.00));
        history20.setEndTime(LocalDateTime.of(2025, 3, 20, 16, 13));
        rideHistoryRepository.save(history20);



        //RideHistory Markus
        RideHistory history21 = new RideHistory();
        history21.setFahrer(fahrerM);
        history21.setBenutzernameFahrer(fahrerM.getUsername());
        history21.setFirstNameFahrer(fahrerM.getFirstName());
        history21.setLastNameFahrer(fahrerM.getLastName());
        history21.setKunde(kunde3);
        history21.setBenutzernameKunde(kunde3.getUsername());
        history21.setFirstnameKunde(kunde3.getFirstName());
        history21.setLastNameKunde(kunde3.getLastName());
        history21.setDistance(125.3 * 1000);
        history21.setDuration(44.0 * 60);
        history21.setBewertungKunde(0);
        history21.setBewertungFahrer(5);
        history21.setPrice(BigDecimal.valueOf(50.00));
        history21.setEndTime(LocalDateTime.of(2025, 11, 18, 10, 9));
        rideHistoryRepository.save(history21);




        //RideHistory Mr Bean

        RideHistory history22 = new RideHistory();
        history22.setFahrer(fahrerB);
        history22.setBenutzernameFahrer(fahrerB.getUsername());
        history22.setFirstNameFahrer(fahrerB.getFirstName());
        history22.setLastNameFahrer(fahrerB.getLastName());
        history22.setKunde(kunde3);
        history22.setBenutzernameKunde(kunde3.getUsername());
        history22.setFirstnameKunde(kunde3.getFirstName());
        history22.setLastNameKunde(kunde3.getLastName());
        history22.setDistance(18.3 * 1000);
        history22.setDuration(66.0 * 60);
        history22.setBewertungKunde(0);
        history22.setBewertungFahrer(5);
        history22.setPrice(BigDecimal.valueOf(53.00));
        history22.setEndTime(LocalDateTime.of(2025, 12, 18, 10, 19));
        rideHistoryRepository.save(history22);




        Bewertung eins = new Bewertung();
        eins.setKunde(fahrer);
        eins.setWert(2);
        // bewertungRepository.save(eins);
        Bewertung eins2 = new Bewertung();
        eins2.setKunde(fahrer);
        eins2.setWert(1);
        // bewertungRepository.save(eins2);

        System.out.println("Testdaten werden gespeichert...");
        // rideHistoryService.saveMethod(req1);
        // rideRequestRepository.save(req1);

        // rideHistoryService.saveMethod(req2);
        // rideHistoryService.saveMethod(req3);
        // rideHistoryService.saveMethod(req4);
       // System.out.println("Testdaten gespeichert!");

        // public void Bewertungtest(){
        User kundeM = userRepository.findById(1).orElseThrow();
        Bewertung einsM = new Bewertung();
        // Bewertung
        eins.setKunde(kundeM);
        eins.setWert(2);
        bewertungRepository.save(einsM);
        // bewertungRepository.save(eins);
        Bewertung eins2M = new Bewertung();
        eins2.setKunde(kundeM);
        eins2.setWert(4);
        bewertungRepository.save(eins2M);
        Bewertung drei = new Bewertung();
        drei.setKunde(kundeM);
        drei.setWert(4);
        bewertungRepository.save(drei);
        Bewertung vier = new Bewertung();
        drei.setKunde(kundeM);
        vier.setWert(4);
        bewertungRepository.save(vier);
        Bewertung fünf = new Bewertung();
        drei.setKunde(kundeM);
        fünf.setWert(5);
        bewertungRepository.save(fünf);
        // bewertungRepository.save(eins2);

        // Bewertung Lisa
        User fahrerLi = userRepository.findById(6).orElseThrow();
        Bewertung einsF = new Bewertung();
        eins.setFahrer(fahrerLi);
        eins.setWert(2);
        bewertungRepository.save(einsF);

        Bewertung einsF2 = new Bewertung();
        einsF2.setFahrer(fahrer);
        einsF2.setWert(3);
        bewertungRepository.save(einsF2);
        Bewertung einsF3 = new Bewertung();
        einsF3.setFahrer(fahrer);
        einsF3.setWert(3);
        bewertungRepository.save(einsF3);
        Bewertung einsF4 = new Bewertung();
        einsF4.setFahrer(fahrer);
        einsF4.setWert(3);
        bewertungRepository.save(einsF4);
        Bewertung einsF5 = new Bewertung();
        einsF5.setFahrer(fahrer);
        einsF5.setWert(4);
        bewertungRepository.save(einsF5);
        Bewertung einsF6 = new Bewertung();
        einsF6.setFahrer(fahrer);
        einsF6.setWert(4);
        bewertungRepository.save(einsF6);
        Bewertung einsF7 = new Bewertung();
        einsF7.setFahrer(fahrer);
        einsF7.setWert(4);
        bewertungRepository.save(einsF7);
        Bewertung einsF8 = new Bewertung();
        einsF8.setFahrer(fahrer);
        einsF8.setWert(4);
        bewertungRepository.save(einsF8);
        Bewertung einsF9 = new Bewertung();
        einsF9.setFahrer(fahrer);
        einsF9.setWert(4);
        bewertungRepository.save(einsF9);
        Bewertung einsF10 = new Bewertung();
        einsF10.setFahrer(fahrer);
        einsF10.setWert(4);
        bewertungRepository.save(einsF10);
        Bewertung einsF11 = new Bewertung();
        einsF11.setFahrer(fahrer);
        einsF11.setWert(4);
        bewertungRepository.save(einsF11);
        Bewertung einsF12 = new Bewertung();
        einsF12.setFahrer(fahrer);
        einsF12.setWert(4);
        bewertungRepository.save(einsF12);
        Bewertung einsF13 = new Bewertung();
        einsF13.setFahrer(fahrer);
        einsF13.setWert(4);
        bewertungRepository.save(einsF13);
        Bewertung einsF14 = new Bewertung();
        einsF14.setFahrer(fahrer);
        einsF14.setWert(4);
        bewertungRepository.save(einsF14);
        Bewertung einsF15 = new Bewertung();
        einsF15.setFahrer(fahrer);
        einsF15.setWert(4);
        bewertungRepository.save(einsF15);
        Bewertung einsF16 = new Bewertung();
        einsF16.setFahrer(fahrer);
        einsF16.setWert(5);
        bewertungRepository.save(einsF16);
        Bewertung einsF17 = new Bewertung();
        einsF17.setKunde(fahrer);
        einsF17.setWert(5);
        bewertungRepository.save(einsF17);
        Bewertung einsF18 = new Bewertung();
        einsF18.setFahrer(fahrer);
        einsF18.setWert(5);
        bewertungRepository.save(einsF18);

        // Bewertun
        User Anna = userRepository.findById(2).orElseThrow();
        Bewertung bewertung = new Bewertung();
        bewertung.setKunde(Anna);
        bewertung.setWert(5);
        bewertungRepository.save(bewertung);
        Bewertung bewertung2 = new Bewertung();
        bewertung2.setKunde(Anna);
        bewertung2.setWert(5);
        bewertungRepository.save(bewertung2);
        Bewertung bewertung3 = new Bewertung();
        bewertung3.setKunde(Anna);
        bewertung3.setWert(2);
        bewertungRepository.save(bewertung3);

        User Timmy = userRepository.findById(4).orElseThrow();
        Bewertung T = new Bewertung();
        T.setKunde(Timmy);
        T.setWert(4);
        bewertungRepository.save(T);
        Bewertung T1 = new Bewertung();
        T1.setKunde(Timmy);
        T1.setWert(4);
        bewertungRepository.save(T1);
        Bewertung T2 = new Bewertung();
        T2.setKunde(Timmy);
        T2.setWert(3);
        bewertungRepository.save(T2);

        User Jack = userRepository.findById(3).orElseThrow();
        Bewertung J = new Bewertung();
        J.setKunde(Jack);
        J.setWert(4);
        bewertungRepository.save(J);
        Bewertung J1 = new Bewertung();
        J1.setKunde(Jack);
        J1.setWert(4);
        bewertungRepository.save(J1);
        Bewertung J2 = new Bewertung();
        J2.setKunde(Jack);
        J2.setWert(4);
        bewertungRepository.save(J2);
        Bewertung J3 = new Bewertung();
        J3.setKunde(Jack);
        J3.setWert(5);
        bewertungRepository.save(J3);

        User Emily = userRepository.findById(5).orElseThrow();
        Bewertung E = new Bewertung();
        E.setKunde(Emily);
        E.setWert(3);
        bewertungRepository.save(E);
        Bewertung E1 = new Bewertung();
        E.setKunde(Emily);
        E1.setWert(4);
        bewertungRepository.save(E1);
        Bewertung E2 = new Bewertung();
        E2.setKunde(Emily);
        E2.setWert(5);
        bewertungRepository.save(E2);

        var lisa_history = rideHistoryRepository.findAllByFahrer_Id(6);
        double sum_distanceL = 0;
        long sum_durationL = 0;

        for (var histroy: lisa_history) {
            sum_distanceL += histroy.getDistance();
            sum_durationL += (long) histroy.getDuration();

        }
        fahrer.setDistanceDriver(sum_distanceL);
        fahrer.setTotalDriveTime(sum_durationL);
        userRepository.save(fahrer);

        var lana_history = rideHistoryRepository.findAllByFahrer_Id(7);
        double sum_distance = 0;
        long sum_duration = 0;
        for (var histroy: lana_history) {
            sum_distance += histroy.getDistance();
            sum_duration += (long) histroy.getDuration();
        }
        fahrerL.setDistanceDriver(sum_distance);
        fahrerL.setTotalDriveTime(sum_duration);
        userRepository.save(fahrerL);
        var bean_history = rideHistoryRepository.findAllByFahrer_Id(9);
        double sum_distanceB = 0;
        long sum_durationB = 0;
        for (var histroy: bean_history) {
            sum_distanceB += histroy.getDistance();
            sum_durationB+= (long) histroy.getDuration();
        }
        fahrerB.setDistanceDriver(sum_distanceB);
        fahrerB.setTotalDriveTime(sum_durationB);
        userRepository.save(fahrerB);
        var markus_history = rideHistoryRepository.findAllByFahrer_Id(8);
        double sum_distanceM = 0;
        long sum_durationM = 0;
        for (var histroy: markus_history) {
            sum_distanceM += histroy.getDistance();
            sum_durationM+= (long) histroy.getDuration();
        }
        fahrerM.setDistanceDriver(sum_distanceM);
        fahrerM.setTotalDriveTime(sum_durationM);
        userRepository.save(fahrerM);
//Bwertung Fahrer
        User Lana= userRepository.findById(7).orElseThrow();
        Bewertung FL=new Bewertung();
        FL.setFahrer(Lana);
        FL.setWert(3);
        bewertungRepository.save(FL);
        Bewertung FL1=new Bewertung();
        FL1.setFahrer(Lana);
        FL1.setWert(3);
        bewertungRepository.save(FL1);
User Markus= userRepository.findById(8).orElseThrow();
        Bewertung FM=new Bewertung();
        FM.setFahrer(Markus);
        FM.setWert(5);
        bewertungRepository.save(FM);
User Bean= userRepository.findById(9).orElseThrow();
        Bewertung FB=new Bewertung();
        FB.setFahrer(Bean);
        FB.setWert(5);
        bewertungRepository.save(FB);

        List<User> users = userRepository.findAll();
        for (var user: users) {
            if (user.getRole() == Role.CUSTOMER) {
                continue;
            }
            List<RideHistory> history_list = rideHistoryRepository.findAllByFahrer_Id(user.getId());
            BigDecimal sum = BigDecimal.ZERO;
            for (var history_entry: history_list) {
               sum = sum.add(history_entry.getPrice());
            }
            user.setTotalEarnings(sum);
            userRepository.save(user);
        }

        System.out.println("Testdaten gespeichert!");
    }

}
