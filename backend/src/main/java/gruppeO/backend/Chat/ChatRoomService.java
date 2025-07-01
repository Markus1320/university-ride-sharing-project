package gruppeO.backend.Chat;

import gruppeO.backend.rideoffer.OfferStatus;
import gruppeO.backend.rideoffer.RideOffer;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class ChatRoomService {

    private final ChatRoomRepository chatRoomRepository;

    public ChatRoomService(ChatRoomRepository chatRoomRepository) {
        this.chatRoomRepository = chatRoomRepository;

    }
@Transactional
    public ChatRoom createChatRoom(RideOffer rideOffer) {
       Optional<ChatRoom> chatRoomOptional = chatRoomRepository.findByRideOffer(rideOffer);
       if (chatRoomOptional.isEmpty()) {
           if (rideOffer.getStatus() == OfferStatus.PENDING) {
               ChatRoom chatRoom = new ChatRoom();
               chatRoom.setRideOffer(rideOffer);
               chatRoom.setFahrer(rideOffer.getFahrerRQ());
               chatRoom.setKunde(rideOffer.getRideRequest().getKundeRQ());
               return chatRoomRepository.save(chatRoom);

           } else {
               throw new IllegalArgumentException("Sie haben noch kein Angebot gemacht oder enthalten");
           }
       }
       throw new IllegalArgumentException("Sie haben bereits einen ChatRoom");
    }

public List<Message> getAllMessages(long chatRoomid){
    Optional<ChatRoom> chatRoomOptional = chatRoomRepository.findById(chatRoomid);
    if (chatRoomOptional.isPresent()) {
        return chatRoomOptional.get().getMessages();
    }
    else throw new IllegalArgumentException("Kein ChatRoom");
    }
}
