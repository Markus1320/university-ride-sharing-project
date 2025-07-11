package gruppeO.backend;

import gruppeO.backend.RideHistory.RideHistory;
import gruppeO.backend.RideHistory.RideHistoryRepository;
import gruppeO.backend.RideHistory.RideHistoryService;
import gruppeO.backend.RideRequest.RideRequest;
import gruppeO.backend.benutzerverwaltung.*;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import java.math.BigDecimal;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;



@ExtendWith(MockitoExtension.class)
public class RideHistoryServiceTest {

    @Mock
    private RideHistoryRepository rideHistoryRepository;

    @Mock
    private UserRepository userRepository;

    @Mock
    private CalculateRating calculateRating;

    @InjectMocks
    private RideHistoryService rideHistoryService;

    @Test
    void shouldAddToTotalDriveTimeOfDriver() {
        // Fahrer mit Startwert
        User fahrer = new User();
        fahrer.setTotalDriveTime(100L);
        fahrer.setUsername("driver1");

        // Kunde nur zur Vollständigkeit
        User kunde = new User();
        kunde.setUsername("kunde1");

        // RideRequest vorbereiten
        RideRequest rideRequest = new RideRequest();
        rideRequest.setFahrerRQ(fahrer);
        rideRequest.setKundeRQ(kunde);
        rideRequest.setDurationRQ(23.7); // wird gerundet zu 24
        rideRequest.setDistanceRQ(5.0);
        rideRequest.setPrice(BigDecimal.valueOf(10.0));
        rideRequest.setId(1L);

        // Methode ausführen
        rideHistoryService.saveMethod(rideRequest);

        // Erwarteter neuer Wert
        long expectedTotalDriveTime = 100 + Math.round(23.7);

        // Prüfung
        assertEquals(expectedTotalDriveTime, fahrer.getTotalDriveTime());

        // Zusätzlich prüfen, ob Fahrer gespeichert wurde
        verify(userRepository).save(fahrer);
    }
    @Test
    void shouldIncrementTotalRidesForDriverAndCustomer() {
        // Vorbereitete Benutzer
        User fahrer = new User();
        fahrer.setTotalRides(2);
        fahrer.setUsername("driver1");

        User kunde = new User();
        kunde.setTotalRides(5);
        kunde.setUsername("kunde1");

        // RideRequest vorbereiten
        RideRequest rideRequest = new RideRequest();
        rideRequest.setFahrerRQ(fahrer);
        rideRequest.setKundeRQ(kunde);
        rideRequest.setDurationRQ(15.0);
        rideRequest.setDistanceRQ(3.5);
        rideRequest.setPrice(BigDecimal.valueOf(8.0));
        rideRequest.setId(2L);

        // Methode ausführen
        rideHistoryService.saveMethod(rideRequest);

        // Erwartete Werte
        assertEquals(3, fahrer.getTotalRides()); // vorher 2
        assertEquals(6, kunde.getTotalRides());  // vorher 5

        // Sicherstellen, dass gespeichert wurde
        verify(userRepository).save(fahrer);
        verify(userRepository).save(kunde);
    }
    @Test
    void shouldAddDistanceToDriverTotal() {
        // Fahrer mit vorhandener Distanz
        User fahrer = new User();
        fahrer.setDistanceDriver(12.5);
        fahrer.setUsername("driver1");

        // Kunde (irrelevant für diesen Test, aber nötig für Methode)
        User kunde = new User();
        kunde.setUsername("kunde1");

        // Neue Fahrt mit 4.2 km
        RideRequest rideRequest = new RideRequest();
        rideRequest.setFahrerRQ(fahrer);
        rideRequest.setKundeRQ(kunde);
        rideRequest.setDistanceRQ(4.2);
        rideRequest.setDurationRQ(12.0);
        rideRequest.setPrice(BigDecimal.valueOf(7.5));
        rideRequest.setId(3L);

        // Methode ausführen
        rideHistoryService.saveMethod(rideRequest);

        // Erwartet: 12.5 + 4.2 = 16.7
        assertEquals(16.7, fahrer.getDistanceDriver(), 0.001);

        // Speichern prüfen
        verify(userRepository).save(fahrer);
    }
    @Test
    void shouldAllowCustomerToRateDriver() {
        // Testdaten
        long rideRequestId = 10L;
        int rating = 5;

        // UserDTO als Kunde
        UserDTO kundeDTO = new UserDTO();
        kundeDTO.setRole(Role.CUSTOMER);

        // Fahrer-Entity mit Bewertung = 0 (noch nicht bewertet)
        User fahrer = new User();
        fahrer.setId(1L);

        // Fahrtobjekt mit leerer Fahrerbewertung
        RideHistory trip = new RideHistory();
        trip.setRideRequestid(rideRequestId);
        trip.setBewertungFahrer(0);
        trip.setFahrer(fahrer);

        // Repository-Mock
        when(rideHistoryRepository.findByRideRequestid(rideRequestId)).thenReturn(Optional.of(trip));

        // Methode ausführen
        rideHistoryService.submitRating(rating, rideRequestId, kundeDTO);

        // Prüfung
        assertEquals(5, trip.getBewertungFahrer()); // Bewertung wurde gesetzt
        verify(calculateRating).addRating(fahrer.getId(), rating); // Bewertung gezählt
        verify(rideHistoryRepository).save(trip); // gespeichert
    }

}
