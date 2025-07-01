package gruppeO.backend.Chat;

import gruppeO.backend.benutzerverwaltung.User;
import gruppeO.backend.rideoffer.RideOffer;
import jakarta.persistence.*;

import java.util.List;

@Entity
public class ChatRoom {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    @ManyToOne
    private User kunde;
    @OneToOne
    private User fahrer;
    @OneToOne
    private RideOffer rideOffer;
    @OneToMany(mappedBy="chatRoom",cascade = CascadeType.ALL,orphanRemoval = true)
    private List <Message> messages;


    public ChatRoom() {}

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public User getKunde() {
        return kunde;
    }

    public void setKunde(User kunde) {
        this.kunde = kunde;
    }

    public User getFahrer() {
        return fahrer;
    }

    public void setFahrer(User fahrer) {
        this.fahrer = fahrer;
    }

    public RideOffer getRideOffer() {
        return rideOffer;
    }

    public void setRideOffer(RideOffer rideOffer) {
        this.rideOffer = rideOffer;
    }

    public List<Message> getMessages() {
        return messages;
    }

    public void setMessages(List<Message> messages) {
        this.messages = messages;
    }
}
