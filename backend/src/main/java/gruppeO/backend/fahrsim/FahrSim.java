package gruppeO.backend.fahrsim;

import gruppeO.backend.RideRequest.RideRequestRepository;
import gruppeO.backend.benutzerverwaltung.User;
import gruppeO.backend.benutzerverwaltung.UserRepository;
import gruppeO.backend.benutzerverwaltung.userprofile.CarClass;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Arrays;

import org.springframework.messaging.simp.SimpMessagingTemplate;


import gruppeO.backend.RideRequest.RideRequest;
import gruppeO.backend.RideRequest.RideRequestService;
import gruppeO.backend.RideRequest.RideRequestStatus;
import gruppeO.backend.RideRequest.RouteInfo;



public class FahrSim extends Thread {


	private final SimpMessagingTemplate simpMessagingTemplate;
	private final RideRequestService rideRequestService;

	private RideRequest rideRequest;
	private double[][] routeCoords;
	private double[] currentPosition;
	private int currentIndex;
	private String customerName;
	private String driverName;

	private boolean isCustomerRegistered = false;
	private boolean isDriverRegistered = false;

	private boolean isSimRunning = false;
	private boolean isSimPaused = false;
	private boolean isSimFinished = false;

	private boolean isRecalculating = false;
	private boolean needRestart = false;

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

		while(!isSimFinished) {
			runSim();
		}
	}

	private void runSim() {
		currentIndex = 0;
		currentPosition = routeCoords[0];
		for (double[] coord : routeCoords) {

			while (this.isSimPaused) {
				_sleep(500);

				if (needRestart) {
					needRestart = false;
					return;
				}
			}

			currentIndex++;
			currentPosition = coord;
			sendToUsers("UPDATE:" + coord[0] + ":" + coord[1]);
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

			if (isRecalculating) {
				sendToUsers("Route wird neuberechnet. Bitte warten Sie!");
				return;
			}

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
		sendToUsers("FINISHED:" + rideRequest.getId()); 
		FahrSimContainer.rideIdToFahrSimMap.remove(rideRequest.getId());
		isSimFinished = true;
		isSimRunning = false;
	}

	public void recalculate(RouteInfo newRouteInfo, BigDecimal newPrice) {
		routeCoords = newRouteInfo.getRouteCoords();	
		rideRequest.updateFromRouteInfo(newRouteInfo, newPrice);
		rideRequestService.saveRideRequest(rideRequest);
		initializeMinMaxSpeed();
		needRestart = true;
		sendToUsers("UPDATE-ROUTE"); 
		isRecalculating = false;
	}

	public double[][] getRemainingWaypointCoords() {
		int[] waypoint_indices = rideRequest.getWaypoint_indices();

		int firstIndex = 0;
		for (int waypoint_index: waypoint_indices) {
			if (currentIndex < waypoint_index) {
				break;
			}
			firstIndex++;
		}

		var waypointCoords = new ArrayList<double[]>();
		waypointCoords.add(currentPosition);
		for (int i = firstIndex; i < waypoint_indices.length; i++) {
			waypointCoords.add(routeCoords[waypoint_indices[i]]);
		}
		
		System.out.println(firstIndex + " " + Arrays.toString(waypoint_indices) + " " +Arrays.deepToString(waypointCoords.toArray(new double[0][])));
		System.out.println(routeCoords[firstIndex]);
		return waypointCoords.toArray(new double[0][]);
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

	public boolean isSimPaused() {
		return isSimPaused;
	}

	public boolean isSimFinished() {
		return isSimFinished;
	}

	public boolean isSimRunning() {
		return isSimRunning;
	}

	public double[] getCurrentPosition() {
		return currentPosition;
	}

	public CarClass getCarClass() {
		return rideRequest.getCarClass();
	}

	public String getGeoJson() {
		return rideRequest.getRouteGeoJson();
	}
}
