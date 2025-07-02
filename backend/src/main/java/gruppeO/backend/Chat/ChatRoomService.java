package gruppeO.backend.Chat;


import gruppeO.backend.benutzerverwaltung.Role;
import gruppeO.backend.benutzerverwaltung.User;
import gruppeO.backend.benutzerverwaltung.UserDTO;
import gruppeO.backend.rideoffer.OfferStatus;
import gruppeO.backend.rideoffer.RideOffer;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import java.util.stream.Collectors;

@Service
public class ChatRoomService {

    private final ChatRoomRepository chatRoomRepository;

    public ChatRoomService(ChatRoomRepository chatRoomRepository) {
        this.chatRoomRepository = chatRoomRepository;

    }

    @Transactional
    public ChatRoom createChatRoom(RideOffer rideOffer) {
        Optional<ChatRoom> chatRoomOptional = chatRoomRepository.findByIds(rideOffer.getFahrerRQ().getId(), rideOffer.getRideRequest().getKundeRQ().getId());
        if (chatRoomOptional.isPresent()) {
            return chatRoomOptional.get();
        }

        if (rideOffer.getStatus() == OfferStatus.PENDING) {
            ChatRoom chatRoom = new ChatRoom();
            //chatRoom.setRideOffer(rideOffer);
            chatRoom.setFahrer(rideOffer.getFahrerRQ());
            chatRoom.setKunde(rideOffer.getRideRequest().getKundeRQ());
            return chatRoomRepository.save(chatRoom);

        }

        throw new IllegalArgumentException("Sie können keine Nachrichten senden, weil keine Anfrage besteht");
    }






    public Map<String,List<Message>> getAllMessages(UserDTO user) {
        List<Message> allmessages = new ArrayList<>();
        List<ChatRoom> chatRooms;
        if (user.getRole() == Role.DRIVER) {
            chatRooms = chatRoomRepository.findAllByFahrer_Id(user.getId());
        } else {
            chatRooms = chatRoomRepository.findAllByKunde_Id(user.getId());
        }
        for (ChatRoom chatRoom : chatRooms) {
            if (chatRoom.getMessages() != null) {
                allmessages.addAll(chatRoom.getMessages());
            }

        }
        Map<String, List<Message>> map = new HashMap<>();
        for (Message message : allmessages) {
            String key;
            if(user.getRole() == Role.DRIVER) {
                key=message.getChatRoom().getKunde().getUsername();

            }else{
                key=message.getChatRoom().getFahrer().getUsername();
            }
            map.computeIfAbsent(key, k -> new ArrayList<>()).add(message);
        }

        return map;

    }

}
