package gruppeO.backend.config;

import gruppeO.backend.Chat.Message;
import gruppeO.backend.benutzerverwaltung.User;
import gruppeO.backend.benutzerverwaltung.UserRepository;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
@Component
public class ChatRoomTest {
    private final UserRepository userRepository;

    public ChatRoomTest(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public Map<String, List<Message>> createTestMessages() {
        User max = userRepository.findById(1L).orElse(null);
        // weiter mit Logik..
        User lisa = userRepository.findById(6L).orElse(null);
        User anna = userRepository.findById(2L).orElse(null);


        List<Message> maxMessages = new ArrayList<>();
        DateTimeFormatter formatter=DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ss");;
        maxMessages.add(createMessage(max, lisa, "Wer wohnt in der Ananas ganz tief im Meer",
                LocalDateTime.parse("2024-01-01T10:00:00", formatter), true));
        maxMessages.add(createMessage(max, lisa, "Spongebob!",
                LocalDateTime.parse("2024-01-01T10:01:00", formatter), true));
        maxMessages.add(createMessage(lisa, max, "Schwammkopf!",
                LocalDateTime.parse("2024-01-01T10:01:00", formatter), false));

        // Nachrichten für Anna
        List<Message> bobMessages = new ArrayList<>();
        bobMessages.add(createMessage(anna, lisa, "Hello there!",
                LocalDateTime.parse("2024-01-02T14:30:00", formatter), false));
        bobMessages.add(createMessage(lisa, anna, "General Kenobi",
                LocalDateTime.parse("2024-01-02T14:30:00", formatter), true));

        Map<String, List<Message>> messagesByUser = new HashMap<>();
        messagesByUser.put("Max", maxMessages);
        messagesByUser.put("Bob", bobMessages);

        return messagesByUser;
    }

    private static Message createMessage(User sender, User receiver, String content, LocalDateTime date, boolean status) {
        Message msg = new Message();
        msg.setSender(sender);
        msg.setContent(content);
        msg.setDate(date);
        msg.setRead(status);
        // Falls du noch Empfänger speichern willst, müsste deine Message-Klasse das auch unterstützen
        // msg.setReceiver(receiver); // falls Receiver-Feld existiert
        return msg;
    }
}


