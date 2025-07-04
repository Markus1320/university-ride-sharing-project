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

    public MessageDTO toMessageDTO(Message message) {
        MessageDTO messageDTO = new MessageDTO();
        messageDTO.setMessageId(message.getId());
        messageDTO.setChatRoomid(message.getChatRoom().getId());
        messageDTO.setContent(message.getContent());
        messageDTO.setSender(message.getSender().getUsername());
        messageDTO.setReceiver(message.getReceiver().getUsername());
        messageDTO.setDate(message.getDate());
        messageDTO.setRead(message.isRead());
        return messageDTO;
    }


    public List<MessageDTO> toMessageDTOList(List<Message> messages) {
        List<MessageDTO> messageDTOs = new ArrayList<>();
        for (Message message : messages) {
            MessageDTO messageDTO = new MessageDTO();
            messageDTO.setContent(message.getContent());
            messageDTO.setMessageId(message.getId());
            //messageDTO.setFahrerDTO(message.getChatRoom().getFahrer());
           // messageDTO.setKundeDTO(message.getChatRoom().getKunde());
            messageDTO.setSender(message.getSender().getUsername());
            messageDTO.setRead(message.isRead());
            messageDTO.setChatRoomid(message.getChatRoom().getId());
            messageDTO.setDate(message.getDate());
            messageDTO.setReceiver(message.getReceiver().getUsername());
            messageDTOs.add(messageDTO);
        }

        return  messageDTOs;
    }

    public Map<String, List<MessageDTO>> getAllMessages(UserDTO user) {

        List<ChatRoom> chatRooms;

        if (user.getRole() == Role.DRIVER) {
            chatRooms = chatRoomRepository.findAllByFahrer_Id(user.getId());
        } else {
            chatRooms = chatRoomRepository.findAllByKunde_Id(user.getId());
        }

        Map<String, List<MessageDTO>> map = new HashMap<>();
        for (ChatRoom chatRoom : chatRooms) {
            String key;
            if (user.getRole() == Role.DRIVER) {
                key = chatRoom.getKunde().getUsername();
            } else {
                key = chatRoom.getFahrer().getUsername();
            }
            key+=":"+chatRoom.getId();
            map.put(key,toMessageDTOList(chatRoom.getMessages()));
        }
        return map;
    }

}

