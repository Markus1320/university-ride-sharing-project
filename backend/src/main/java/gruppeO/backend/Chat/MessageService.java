package gruppeO.backend.Chat;

import gruppeO.backend.benutzerverwaltung.Role;
import gruppeO.backend.benutzerverwaltung.User;
import gruppeO.backend.benutzerverwaltung.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.Optional;

@Service
public class MessageService {
    private final MessageRepository messageRepository;
    private final ChatRoomRepository chatRoomRepository;
    private final UserRepository userRepository;

    public MessageService(MessageRepository messageRepository, ChatRoomRepository chatRoomRepository, UserRepository userRepository) {
        this.messageRepository = messageRepository;
        this.chatRoomRepository = chatRoomRepository;
        this.userRepository = userRepository;
    }

    @Transactional
   // public void sendMessage(long chatRoomId, Message message, User sender) {
            public void sendMessage(MessageDTO message){
        Optional<ChatRoom> chatRoom = chatRoomRepository.findById(message.getChatRoomid());
       Optional<User>  sender= userRepository.findByUsername(message.getSender());

        if (chatRoom.isPresent()&&sender.isPresent()) {
            Message messagesave = new Message();
            messagesave.setContent(message.getContent());
            messagesave.setChatRoom(chatRoom.get());
            messagesave.setIsRead(false);
            messagesave.setSender(sender.get());
            messagesave.setDate(LocalDateTime.now());
            messageRepository.save(messagesave);
        } else {
            throw new IllegalArgumentException("Es existiert kein ChatRoom");
        }


    }

//bearbeiten
@Transactional
    public void editMessage(long chatRoomId, Message message, User sender) {
        ChatRoom chatRoom = chatRoomRepository.findById(chatRoomId).orElseThrow(() -> new IllegalArgumentException("Es existiert kein ChatRoom"));
    if(chatRoom.getId() != message.getChatRoom().getId()) {
        throw new IllegalArgumentException("Nachricht gehört nicht zum ChatRoom");
    }

           Message messageedit =messageRepository.findById(message.getId()).orElseThrow(() -> new IllegalArgumentException("Ihre Nachricht wurde nicht gefunden"));

               if(!messageedit.getSender().equals(sender)) {
                   throw new IllegalArgumentException("Sie haben keine Berechtigung die Nachricht zu bearbeiten");
               }

               if(messageedit.isRead()) {
                   throw new IllegalArgumentException("Ihre Nachricht wurde bereits gelesen");

               }
               messageedit.setContent(message.getContent());
               messageRepository.save(messageedit);
    }

    //löschen
    @Transactional
    public void deleteMessage(long chatRoomId, Message message,User sender) {
        //
        ChatRoom chatRoom = chatRoomRepository.findById(chatRoomId).orElseThrow(() -> new IllegalArgumentException("Es existiert kein ChatRoom"));
if(chatRoom.getId() != message.getChatRoom().getId()) {
    throw new IllegalArgumentException("Nachricht gehört nicht zum ChatRoom");
}
            Message messagedelete = messageRepository.findById(message.getId()).orElseThrow(() -> new IllegalArgumentException("Ihre Nachricht konnte nicht gefunden werden"));


                if (!messagedelete.getSender().equals(sender)) {
                    throw new IllegalArgumentException("Sie haben keine Berechtigung die Nachricht zu löschen");
                }
                if (messagedelete.isRead()) {
                  throw new IllegalArgumentException("Ihre Nachricht wurde bereits gelesen");

                }
        this.messageRepository.deleteById(message.getId());

    }

    public String findUser(String from, MessageDTO message) {

        Optional<User> sender= userRepository.findByUsername(from);
        Optional<ChatRoom> chatRoom = chatRoomRepository.findById(message.getChatRoomid());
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
            throw new IllegalArgumentException("Es existiert kein User");
        }
    }

}



