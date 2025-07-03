package gruppeO.backend.Chat;


import gruppeO.backend.benutzerverwaltung.User;
import gruppeO.backend.benutzerverwaltung.UserDTO;
import gruppeO.backend.benutzerverwaltung.UserRepository;
import gruppeO.backend.benutzerverwaltung.UserService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.security.Principal;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("api/ChatRoom")
public class ChatRoomController {
    private final ChatRoomService chatRoomService;
    private final UserService Userservice;
    private final UserRepository userRepository;
    private final UserService userService;

    public ChatRoomController(ChatRoomService chatRoomService, UserService Userservice, UserRepository userRepository, UserService userService) {
        this.chatRoomService = chatRoomService;
        this.Userservice = Userservice;
        this.userRepository = userRepository;
        this.userService = userService;
    }

    @GetMapping("/getAll")
    public ResponseEntity<Map<String, List<MessageDTO>>> findAll(Principal principal) {
        Optional<User> user = Userservice.getUserByUsername(principal.getName());


        if (user.isPresent()) {
            UserDTO dto=userService.toDTO(user.get());
            try {
                Map<String, List<MessageDTO>> AllMessages = chatRoomService.getAllMessages(dto);
                return new ResponseEntity<>(AllMessages, HttpStatus.OK);
            } catch (Exception e) {
                return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
            }
        }

        return new ResponseEntity<>(null, HttpStatus.NOT_FOUND);
    }


}

