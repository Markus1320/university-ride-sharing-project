package gruppeO.backend;
import static org.junit.jupiter.api.Assertions.*;

import gruppeO.backend.RideRequest.RideRequestDTO;
import gruppeO.backend.RideRequest.RideRequestService;
import gruppeO.backend.benutzerverwaltung.userprofile.CarClass;
import org.junit.jupiter.api.Test;
import java.math.BigDecimal;

public class PriceTest {

    // Wir brauchen keine echten Services, nur eine Instanz mit null-Parametern
    private final RideRequestService rideRequestService = new RideRequestService(
            null, null, null, null, null, null);

    @Test
    void testCalculatePriceSmallCar() {
        RideRequestDTO dto = new RideRequestDTO();
        dto.setCarClassDTO(CarClass.SMALL);

        BigDecimal price = rideRequestService.calculatePrice(dto, 5000); // 5km

        assertEquals(new BigDecimal("5.00"), price); // 1.0 * 5000 / 1000 = 5.00
    }

    @Test
    void testCalculatePriceMediumCar() {
        RideRequestDTO dto = new RideRequestDTO();
        dto.setCarClassDTO(CarClass.MEDIUM);

        BigDecimal price = rideRequestService.calculatePrice(dto, 3000); // 3km

        assertEquals(new BigDecimal("6.00"), price); // 2.0 * 3000 / 1000 = 6.00
    }

    @Test
    void testCalculatePriceDeluxeCar() {
        RideRequestDTO dto = new RideRequestDTO();
        dto.setCarClassDTO(CarClass.DELUXE);

        BigDecimal price = rideRequestService.calculatePrice(dto,1000); // 1km

        assertEquals(new BigDecimal("10.00"), price); // 10.0 * 1000 / 1000 = 10.00
    }
}
