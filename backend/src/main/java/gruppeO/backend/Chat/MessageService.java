package gruppeO.backend.Chat;

import gruppeO.backend.benutzerverwaltung.Role;
import gruppeO.backend.benutzerverwaltung.User;
import gruppeO.backend.benutzerverwaltung.UserRepository;
import gruppeO.backend.rideoffer.OfferStatus;
import gruppeO.backend.rideoffer.RideOfferRepository;
import gruppeO.backend.rideoffer.RideOfferService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class MessageService {
    private final MessageRepository messageRepository;
    private final ChatRoomRepository chatRoomRepository;
    private final UserRepository userRepository;
    private final ChatRoomService chatRoomService;
    private final RideOfferRepository rideOfferRepository;

    public MessageService(MessageRepository messageRepository, ChatRoomRepository chatRoomRepository, UserRepository userRepository, ChatRoomService chatRoomService,RideOfferService rideOfferService,RideOfferRepository rideOfferRepository) {
        this.messageRepository = messageRepository;
        this.chatRoomRepository = chatRoomRepository;
        this.userRepository = userRepository;
        this.chatRoomService = chatRoomService;
        this.rideOfferRepository = rideOfferRepository;

    }

    @Transactional
    public MessageDTO sendMessage(MessageDTO message){
        Optional<ChatRoom> chatRoom = chatRoomRepository.findById(message.getChatRoomid());
       Optional<User>  sender= userRepository.findByUsername(message.getSender());
       Optional<User>  receiver= userRepository.findByUsername(message.getReceiver());


        if (chatRoom.isPresent()&&sender.isPresent()&&receiver.isPresent()) {
            rideOfferRepository.findByFahrerRQAndStatus(chatRoom.get().getFahrer(), OfferStatus.PENDING).orElseThrow(()->new RuntimeException("Sie haben kein Angebot vorliegen und können keine Nachrichten schicken"));
            Message messagesave = new Message();
            messagesave.setContent(message.getContent());
            messagesave.setChatRoom(chatRoom.get());
            messagesave.setIsRead(false);
            messagesave.setSender(sender.get());
            messagesave.setDate(LocalDateTime.now());
            messagesave.setReceiver(receiver.get());
            messageRepository.save(messagesave);
            return chatRoomService.toMessageDTO(messagesave);
        } else {
            throw new IllegalArgumentException("Es existiert kein ChatRoom");
        }


    }

//bearbeiten
    @Transactional
    public void editMessage(MessageDTO messageedit) {
        ChatRoom chatRoom = chatRoomRepository.findById(messageedit.getChatRoomid()).orElseThrow(() -> new IllegalArgumentException("Es existiert kein ChatRoom"));
         if(chatRoom.getId() != messageedit.getChatRoomid()) {

         throw new IllegalArgumentException("Nachricht gehört nicht zum ChatRoom");
      }

           Message messageToedit =messageRepository.findById(messageedit.getMessageId()).orElseThrow(() -> new IllegalArgumentException("Ihre Nachricht wurde nicht gefunden"));

               if(!messageedit.getSender().equals(messageToedit.getSender().getUsername())) {
                   throw new IllegalArgumentException("Sie haben keine Berechtigung die Nachricht zu bearbeiten");
               }

               if(messageToedit.isRead()) {
                   throw new IllegalArgumentException("Ihre Nachricht wurde bereits gelesen");

               }
               messageToedit.setContent(messageedit.getContent());
               messageRepository.save(messageToedit);
    }

    //löschen
    @Transactional
    public void deleteMessage(MessageDTO messagedelete) {

        ChatRoom chatRoom = chatRoomRepository.findById(messagedelete.getChatRoomid()).orElseThrow(() -> new IllegalArgumentException("Es existiert kein ChatRoom"));

    if(chatRoom.getId() != messagedelete.getChatRoomid()) {
     throw new IllegalArgumentException("Nachricht gehört nicht zum ChatRoom");
    }
            Message messageTodelete = messageRepository.findById(messagedelete.getMessageId()).orElseThrow(() -> new IllegalArgumentException("Ihre Nachricht konnte nicht gefunden werden"));


                if (!messagedelete.getSender().equals(messageTodelete.getSender().getUsername())) {
                    throw new IllegalArgumentException("Sie haben keine Berechtigung die Nachricht zu löschen");
                }
                if (messageTodelete.isRead()) {
                  throw new IllegalArgumentException("Ihre Nachricht wurde bereits gelesen");

                }
        this.messageRepository.deleteById(messageTodelete.getId());

    }


//Empfänger suchen
    public String findUser(String from, long roomid) {

        Optional<User> sender= userRepository.findByUsername(from);
        Optional<ChatRoom> chatRoom = chatRoomRepository.findById(roomid);

        if(sender.isPresent()&&chatRoom.isPresent()) {
            User sendto=sender.get();
            ChatRoom chat=chatRoom.get();
            if (sendto.getRole() == Role.CUSTOMER) {
                sendto = chat.getFahrer();
            } else {
                sendto = chat.getKunde();
            }

            return sendto.getUsername();
        }
        else {
            throw new IllegalArgumentException("Es existiert kein Empfänger");
        }
    }

 //lesen von Nachrichten
@Transactional
    public void readMessage(long id, User sender) {
        ChatRoom chatRoom=chatRoomRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("Es existiert kein ChatRoom"));
        List<Message> unread=messageRepository.findByUnread(chatRoom.getId());


        for(Message message:unread) {
            if(!(message.getSender().getUsername().equals(sender.getUsername()))) {
                message.setIsRead(true);
            }

            messageRepository.save(message);
        }

    }

}



