package gruppeO.backend.fahrsim;

import java.util.Arrays;

import org.springframework.messaging.simp.SimpMessagingTemplate;

import gruppeO.backend.RideRequest.RideRequest;
import gruppeO.backend.RideRequest.RideRequestService;
import gruppeO.backend.RideRequest.RideRequestStatus;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;

// import gruppeO.backend.benutzerverwaltung.User;

public class FahrSim extends Thread {

	private final SimpMessagingTemplate simpMessagingTemplate;
	private final RideRequestService rideRequestService;

	private RideRequest rideRequest;
	private double[][] routeCoords;
	private String customerName;
	private String driverName;

	private boolean isCustomerRegistered = false;
	private boolean isDriverRegistered = false;

	private boolean isSimRunning = false;
	private boolean isSimPaused = false;
	private int simSpeed = 100;

	public FahrSim(SimpMessagingTemplate simpMessagingTemplate, RideRequestService rideRequestService, RideRequest rideRequest) {
		this.simpMessagingTemplate = simpMessagingTemplate;
		this.rideRequest = rideRequest;
		this.customerName = rideRequest.getKundeRQ().getUsername();
		this.driverName = rideRequest.getFahrerRQ().getUsername();
		this.routeCoords = rideRequest.getRouteCoords();
		this.rideRequestService = rideRequestService;
	}

	@Override
	public void run() {

		System.out.println("Started Sim!");
		this.isSimRunning = true;

		for (double[] arr : routeCoords) {

			while (this.isSimPaused) {
				_sleep(500);
			}

			sendToUsers("UPDATE:" + arr[0] + ":" + arr[1]);
			_sleep(simSpeed);
		}

		finishRide();
	}

	public void startSim() {
		
		if (!isCustomerRegistered) {
			sendToUsers("Der Kunde ist noch nicht da!");
			return;
		}

		if (!isDriverRegistered) {
			sendToUsers("Der Fahrer ist noch nicht da!");
			return;
		}

		if (!isSimRunning) {
			start();

			sendToUsers("START");

		}

		if (this.isSimPaused && this.isSimRunning) {

			sendToUsers("START");

			this.isSimPaused = false;
			return;
		}

	}

	public void pauseSim() {
		this.isSimPaused = true;

		sendToUsers("PAUSE");
	}

	public void updateSpeed(int speed) {
		this.simSpeed = 200 * (1 - (speed / 100));
		sendToUsers("SPEED:" + speed);
	}

	private void sendToUsers(String command) {

		simpMessagingTemplate.convertAndSendToUser(customerName, "/topic/listen", command);
		simpMessagingTemplate.convertAndSendToUser(driverName, "/topic/listen", command);

	}

	public void registerCustomer() {
		isCustomerRegistered = true;
		sendToUsers(customerName + " ist eingestiegen!");
	}

	public void registerDriver() {
		isDriverRegistered = true;
		sendToUsers(driverName + " ist eingestiegen!");
	}

	private void finishRide() {
		rideRequest.setStatus(RideRequestStatus.BEENDET);
		rideRequestService.endDrive(rideRequest);
		rideRequestService.pay(rideRequest);
		sendToUsers("FINISHED:" + rideRequest.getId()); 
		FahrSimContainer.rideIdToFahrSimMap.remove(rideRequest.getId());
	}

	private void _sleep(int ms) {

		try {
			sleep(ms);
		} catch (InterruptedException e) {
			throw new RuntimeException("Interrupts are not supported!");
		}
	}
}
