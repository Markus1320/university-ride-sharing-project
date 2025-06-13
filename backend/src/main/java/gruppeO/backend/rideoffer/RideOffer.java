package gruppeO.backend.rideoffer;

import gruppeO.backend.RideRequest.RideRequest;
import gruppeO.backend.benutzerverwaltung.User;
import jakarta.persistence.*;

@Entity
public class RideOffer {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    private User fahrerRQ;

    @ManyToOne
    @JoinColumn(name = "ride_request_id", nullable = false)
    private RideRequest rideRequest;

    @Enumerated(EnumType.STRING)
    private OfferStatus status;

    public RideOffer() {}
    public RideOffer(User FahrerRQ, RideRequest rideRequest, OfferStatus status) {
        this.fahrerRQ = FahrerRQ;
        this.rideRequest = rideRequest;
        this.status = status;
    }

    // Getter & Setter
    public Long getId() { return id; }
    public User getFahrerRQ() { return fahrerRQ; }
    public RideRequest getRideRequest() { return rideRequest; }
    public OfferStatus getStatus() { return status; }
    public void setStatus(OfferStatus status) { this.status = status; }
}

enum OfferStatus {
    PENDING,    // Angebot gemacht, noch offen
    ACCEPTED,   // Vom Kunden angenommen
    REJECTED    // Vom Kunden abgelehnt oder durch andere Annahme automatisch abgelehnt
}