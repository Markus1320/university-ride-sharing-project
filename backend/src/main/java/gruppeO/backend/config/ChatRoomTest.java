package gruppeO.backend.config;

import gruppeO.backend.Chat.ChatRoom;
import gruppeO.backend.Chat.ChatRoomRepository;
import gruppeO.backend.Chat.Message;
import gruppeO.backend.Chat.MessageRepository;
import gruppeO.backend.benutzerverwaltung.User;
import gruppeO.backend.benutzerverwaltung.UserRepository;
import org.springframework.stereotype.Component;
import java.time.LocalDateTime;


@Component
public class ChatRoomTest {
    private final UserRepository userRepository;
    private final ChatRoomRepository chatRoomRepository;
    private final MessageRepository messageRepository;

    public ChatRoomTest( UserRepository userRepository, ChatRoomRepository chatRoomRepository, MessageRepository messageRepository) {
        this.userRepository = userRepository;
        this.chatRoomRepository = chatRoomRepository;
        this.messageRepository = messageRepository;
    }

    public void createTestData(){
        if (!messageRepository.findAll().isEmpty()) {
            System.out.println(" Nachrichten schon vorhanden");
            return;
        }

        User max = userRepository.findById(1).orElseThrow();
        User lisa= userRepository.findById(6).orElseThrow();
        User bean=userRepository.findById(9).orElseThrow();
        ChatRoom chatRoom = new ChatRoom();
        chatRoom.setFahrer(lisa);
        chatRoom.setKunde(max);
        chatRoomRepository.save(chatRoom);

        Message message = new Message();
        message.setSender(max);
        message.setIsRead(true);
        message.setContent("Hallo, kannst du mich fahren?");
        message.setChatRoom(chatRoom);
        message.setReceiver(lisa);
        message.setDate(LocalDateTime.of(2025,7,18,12,0));
        messageRepository.save(message);

        Message message1 = new Message();
        message1.setSender(lisa);
        message1.setIsRead(true);
        message1.setContent("Ja, klar");
        message1.setChatRoom(chatRoom);
        message1.setReceiver(max);
        message1.setDate(LocalDateTime.of(2025,7,18,12,3));
        messageRepository.save(message1);

        Message message2 = new Message();
        message2.setSender(max);
        message2.setIsRead(true);
        message2.setContent("Ich verspäte mich etwas");
        message2.setChatRoom(chatRoom);
        message2.setReceiver(lisa);
        message2.setDate(LocalDateTime.of(2025,7,18,12,15));
        messageRepository.save(message2);

        Message message3 = new Message();
        message3.setSender(lisa);
        message3.setIsRead(false);
        message3.setContent("Nicht schlimm!");
        message3.setChatRoom(chatRoom);
        message3.setReceiver(max);
        message3.setDate(LocalDateTime.of(2025,7,18,12,19));
        messageRepository.save(message3);

/*
        ChatRoom chatRoom2 = new ChatRoom();
        chatRoom2.setFahrer(bean);
        chatRoom2.setKunde(max);
        chatRoomRepository.save(chatRoom2);

        Message message4 = new Message();
        message4.setSender(max);
        message4.setIsRead(true);
        message4.setContent("Danke für die tolle Fahrt");
        message4.setChatRoom(chatRoom2);
        messageRepository.save(message4);

        Message message5 = new Message();
        message5.setSender(bean);
        message5.setIsRead(false);
        message5.setContent("Gerne, danke für die Bewertung");
        message5.setChatRoom(chatRoom2);
        messageRepository.save(message5);

 */



        System.out.println("Chat gespeichert");

    }


}

