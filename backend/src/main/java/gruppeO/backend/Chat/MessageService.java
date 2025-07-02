package gruppeO.backend.Chat;

import gruppeO.backend.benutzerverwaltung.Role;
import gruppeO.backend.benutzerverwaltung.User;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Service
public class MessageService {
    private final MessageRepository messageRepository;
    private final ChatRoomRepository chatRoomRepository;

    public MessageService(MessageRepository messageRepository, ChatRoomRepository chatRoomRepository) {
        this.messageRepository = messageRepository;
        this.chatRoomRepository = chatRoomRepository;
    }

    @Transactional
    public void sendMessage(long chatRoomId, Message message, User sender) {
        Optional<ChatRoom> chatRoom = chatRoomRepository.findById(chatRoomId);
        if (chatRoom.isPresent()) {
            Message messagesave = new Message();
            messagesave.setContent(message.getContent());
            messagesave.setChatRoom(chatRoom.get());
            messagesave.setIsRead(true);
            messagesave.setSender(sender);
            messagesave.setDate(message.getDate());
            messageRepository.save(messagesave);
        } else {
            throw new IllegalArgumentException("Es existiert kein ChatRoom");
        }


    }


@Transactional
    public void editMessage(long chatRoomId, Message message, User sender) {
        Optional<ChatRoom> chatRoom = chatRoomRepository.findById(chatRoomId);

        if(chatRoom.isPresent()) {
           Optional<Message> messageedit =messageRepository.findById(message.getId());
           if(messageedit.isPresent()) {
               if(!message.getSender().equals(sender)) {
                   throw new IllegalArgumentException("Sie haben keine Berechtigung die Nachricht zu bearbeiten");
               }

               if(!messageedit.get().isRead()) {
                   messageedit.get().setContent(message.getContent());
                   messageRepository.save(messageedit.get());

               }
               else {
                  throw new IllegalArgumentException("Ihre Nachricht wurde bereits gelesen");
               }
           }
           else {
               throw new IllegalArgumentException("Ihre Nachricht konnte nicht gefunden werden und kann nicht bearbeitet werden");
           }
        }
        else {
            throw new IllegalArgumentException("Es existiert kein ChatRoom");
        }
    }
    @Transactional
    public void deleteMessage(long chatRoomId, Message message,User sender) {
        Optional<ChatRoom> chatRoom = chatRoomRepository.findById(chatRoomId);
        if(chatRoom.isPresent()) {
            Optional<Message> messagedelete = messageRepository.findById(message.getId());

            if(messagedelete.isPresent()) {
                if(!messagedelete.get().isRead()){
                this.messageRepository.deleteById(message.getId());

            }
            else {
                throw new IllegalArgumentException("Ihre Nachricht wurde bereits gelesen und kann nicht gelöscht werden");
            }

            }
            else throw new IllegalArgumentException("Ihre Nachricht konnte nicht gefunden werden");


        }
        else throw new IllegalArgumentException("Es existiert kein ChatRoom");

    }

    public String findUser(User from, Message message) {
        User sendto;
        if(from.getRole()== Role.CUSTOMER){
           sendto = message.getChatRoom().getFahrer();
        }
        else{
            sendto = message.getChatRoom().getKunde();
        }
        return sendto.getUsername();
    }

}



