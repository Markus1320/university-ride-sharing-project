package gruppeO.backend;


import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import gruppeO.backend.RideRequest.RideRequest;
import gruppeO.backend.RideRequest.RideRequestRepository;
import gruppeO.backend.RideRequest.RideRequestStatus;
import gruppeO.backend.benutzerverwaltung.*;
import gruppeO.backend.rideoffer.*;
import org.junit.jupiter.api.BeforeEach;
import org.springframework.beans.factory.annotation.Autowired;
import gruppeO.backend.benutzerverwaltung.Role;
import gruppeO.backend.RideHistory.RideHistoryRepository;
import org.springframework.transaction.annotation.Transactional;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
@SpringBootTest
class BackendApplicationTests {

	@Autowired
	private RideOfferService rideOfferService;

	@Autowired
	private RideOfferRepository rideOfferRepository;

	@Autowired
	private RideRequestRepository rideRequestRepository;

	@Autowired
	private UserRepository userRepository;
	@Autowired
	private RideHistoryRepository rideHistoryRepository;

	private User testDriver;
	private User testCustomer;
	private RideRequest testRideRequest;

	@Transactional
	@BeforeEach
	void setup() {
		rideHistoryRepository.deleteAll();
		rideOfferRepository.deleteAll();
		rideRequestRepository.deleteAll();
		userRepository.deleteAll();


		testDriver.setUsername("Lisa");
		testDriver.setEmail("lisa-sep@gmail.de");
		testDriver.setRole(Role.DRIVER);
		userRepository.save(testDriver);


		testCustomer.setUsername("Max");
		testCustomer.setEmail("max.sepdrive@gmail.com");
		testCustomer.setRole(Role.CUSTOMER);
		userRepository.save(testCustomer);

		testRideRequest = new RideRequest();
		testRideRequest.setKundeRQ(testCustomer);
		testRideRequest.setStatus(RideRequestStatus.AKTIV);
		testRideRequest.setActive(true);
		rideRequestRepository.save(testRideRequest);
	}

	@Test
	void testCreateOffer_success() {
		RideOfferDTO dto = rideOfferService.createOffer(testDriver, testRideRequest);

		assertNotNull(dto);
		assertEquals(testRideRequest.getId(), dto.getRideRequestId());
		assertEquals(OfferStatus.PENDING, dto.getStatus());
		assertFalse(dto.isActive());
	}
}