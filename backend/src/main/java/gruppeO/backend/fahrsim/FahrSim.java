package gruppeO.backend.fahrsim;

import gruppeO.backend.RideRequest.RideRequestRepository;
import gruppeO.backend.benutzerverwaltung.User;
import gruppeO.backend.benutzerverwaltung.UserRepository;
import org.springframework.messaging.simp.SimpMessagingTemplate;

import gruppeO.backend.RideRequest.RideRequest;
import gruppeO.backend.RideRequest.RideRequestService;
import gruppeO.backend.RideRequest.RideRequestStatus;



public class FahrSim extends Thread {


	private final SimpMessagingTemplate simpMessagingTemplate;
	private final RideRequestService rideRequestService;

	private long totalSimulatedTime = 0;
	private RideRequest rideRequest;
	private double[][] routeCoords;
	private String customerName;
	private String driverName;

	private boolean isCustomerRegistered = false;
	private boolean isDriverRegistered = false;

	private boolean isSimRunning = false;
	private boolean isSimPaused = false;

	private int minSpeed;
	private int maxSpeed;
	private int simSpeed;

	public FahrSim(SimpMessagingTemplate simpMessagingTemplate, RideRequestService rideRequestService, RideRequest rideRequest) {
		this.simpMessagingTemplate = simpMessagingTemplate;
		this.rideRequest = rideRequest;
		this.customerName = rideRequest.getKundeRQ().getUsername();
		this.driverName = rideRequest.getFahrerRQ().getUsername();
		this.routeCoords = rideRequest.getRouteCoords();
		this.rideRequestService = rideRequestService;


		initializeMinMaxSpeed();
	}

	@Override
	public void run() {

		this.isSimRunning = true;
		sendToUsers("Die Fahrt hat begonnen!");

		for (double[] coord : routeCoords) {

			while (this.isSimPaused) {
				_sleep(500);
			}

			sendToUsers("UPDATE:" + coord[0] + ":" + coord[1]);
			_sleep(simSpeed);
			totalSimulatedTime += simSpeed;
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
		if (speed > 100 || speed < 0) return;
		this.simSpeed = minSpeed + (maxSpeed - minSpeed) * (speed / 100);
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

		User fahrer = rideRequest.getFahrerRQ();
		long bisherigeZeit = fahrer.getTotalDriveTime();
		long neueZeit = bisherigeZeit + (totalSimulatedTime / 1000 / 60); // Umrechnung ms in Minuten
		fahrer.setTotalDriveTime(neueZeit);
		rideRequestService.saveUser(fahrer);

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

	private void initializeMinMaxSpeed() {

		int len = routeCoords.length;
		if (len == 0) throw new RuntimeException("Empty routeCoords");
		minSpeed = 30 * 1000 / len;
		maxSpeed = 3 * 1000 / len;
		simSpeed = (minSpeed + maxSpeed) / 2;

	}
}
