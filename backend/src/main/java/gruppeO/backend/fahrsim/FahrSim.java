package gruppeO.backend.fahrsim;

import org.springframework.messaging.simp.SimpMessagingTemplate;

import gruppeO.backend.RideRequest.RideRequest;

// import gruppeO.backend.benutzerverwaltung.User;

public class FahrSim extends Thread {

	private final SimpMessagingTemplate simpMessagingTemplate;

	private RideRequest rideRequest;
	private double[][] routeCoords = TestRouteCoords.routeCoords;
	private String customerName = "Anna";
	private String driverName = "Max";

	private boolean isSimRunning = false;
	private boolean isSimPaused = false;
	private int simSpeed = 100;
	private int registeredUsers = 0;

	public FahrSim(SimpMessagingTemplate simpMessagingTemplate, RideRequest rideRequest) {
		this.simpMessagingTemplate = simpMessagingTemplate;
		this.rideRequest = rideRequest;
		this.customerName = rideRequest.getKundeRQ().getUsername();
		this.driverName = rideRequest.getFahrerRQ().getUsername();
		this.routeCoords = rideRequest.getRouteCoords();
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
	}

	public void startSim() {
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

	public void incrementRegisteredUsers() {
		this.registeredUsers += 1;
	}

	public int getRegisteredUsers() {
		return registeredUsers;
	}

	private void sendToUsers(String command) {

		simpMessagingTemplate.convertAndSendToUser(customerName, "/topic/listen", command);
		simpMessagingTemplate.convertAndSendToUser(driverName, "/topic/listen", command);

	}

	private void _sleep(int ms) {

		try {
			sleep(ms);
		} catch (InterruptedException e) {
			throw new RuntimeException("Interrupts are not supported!");
		}
	}
}
