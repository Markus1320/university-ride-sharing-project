package gruppeO.backend.Chat;


import gruppeO.backend.benutzerverwaltung.User;
import gruppeO.backend.benutzerverwaltung.UserService;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.web.bind.annotation.RestController;
import java.security.Principal;


@RestController
public class MessageController {
private final MessageService messageService;
private final UserService Userservice;
private final SimpMessagingTemplate messagingTemplate;
private final ChatRoomService chatRoomService;

public MessageController(MessageService messageService,UserService Userservice, SimpMessagingTemplate messagingTemplate, ChatRoomService chatRoomService) {
    this.messageService = messageService;
    this.Userservice = Userservice;
    this.messagingTemplate = messagingTemplate;
    this.chatRoomService = chatRoomService;

}

  @MessageMapping("/chat/send")

    public void send (@Payload MessageDTO message, Principal principal ) {
      User sender = this.Userservice.getUserByUsername(principal.getName()).orElseThrow(() -> new IllegalArgumentException("Der Sender konnte nicht gefunden werden"));
      System.out.println("Ist im Controller");

   try {
       MessageDTO messageTosend = messageService.sendMessage(message);

       String tosend = messageService.findUser(sender.getUsername(), message.getChatRoomid());


       System.out.println("Username:" + tosend);
       messagingTemplate.convertAndSendToUser(tosend, "/topic/chat/send", messageTosend);
       System.out.println("Message sent");
       messagingTemplate.convertAndSendToUser(sender.getUsername(), "/topic/chat/send", messageTosend);
       System.out.println("Message sent");
   }
        catch(Exception e){
       MessageDTO error = new MessageDTO();
       error.setContent(e.getMessage());
          messagingTemplate.convertAndSendToUser(sender.getUsername(), "/topic/chat/send",error);

      }


    }



 @MessageMapping("/chat/edit")
    public void edited(@Payload MessageDTO messageedit, Principal principal) {
     System.out.println("Ist im Controller:bearbeiten");
    User sender=this.Userservice.getUserByUsername(principal.getName()).orElseThrow(() -> new IllegalArgumentException("Der Sender konnte nicht gefunden"));

      try{
          System.out.println("wird bearbeitet.....");

          messageService.editMessage(messageedit);
          String tosend=messageService.findUser(sender.getUsername(),messageedit.getChatRoomid());

          messagingTemplate.convertAndSendToUser(sender.getUsername(),"/topic/chat/edited",messageedit);
          messagingTemplate.convertAndSendToUser(tosend,"/topic/chat/edited",messageedit);
          System.out.println("Message edited");
      }
      catch(Exception e){
          MessageDTO error = new MessageDTO();
          error.setContent(e.getMessage());
          messagingTemplate.convertAndSendToUser(sender.getUsername(),"/topic/chat/edited",error);
      }
    }





    @MessageMapping("/chat/delete")
    public void delete(@Payload MessageDTO messagedelete, Principal principal) {
     System.out.println("Ist im Controller:löschen");
    User sender=this.Userservice.getUserByUsername(principal.getName()).orElseThrow(()-> new IllegalArgumentException("Der Sender konnte nicht gefunden"));

        try {
            System.out.println("wird gelöscht....");

            messageService.deleteMessage(messagedelete);
            String tosend = messageService.findUser(sender.getUsername(), messagedelete.getChatRoomid());
            messagingTemplate.convertAndSendToUser(sender.getUsername(),"/topic/chat/deleted",messagedelete);
            messagingTemplate.convertAndSendToUser(tosend, "/topic/chat/deleted", messagedelete);
            System.out.println("Message deleted");
        }
        catch(Exception e){
           MessageDTO error = new MessageDTO();
           error.setContent(e.getMessage());
            messagingTemplate.convertAndSendToUser(sender.getUsername(),"/topic/chat/edited",error);
        }


    }



    @MessageMapping("/chat/read")
    public void read(@Payload String id, Principal principal) {
        System.out.println("Ist im Controller"+id);

        User sender=this.Userservice.getUserByUsername(principal.getName()).orElseThrow(()-> new IllegalArgumentException("Der Sender konnte nicht gefunden"));
        try {
            long ChatRoomid = Long.parseLong(id);

            String tosend = messageService.findUser(sender.getUsername(), ChatRoomid);

            messageService.readMessage(ChatRoomid, sender);

            messagingTemplate.convertAndSendToUser(sender.getUsername(), "/topic/chat/read", tosend + ":" + id);
            messagingTemplate.convertAndSendToUser(tosend, "/topic/chat/read", tosend + ":" + id);
            System.out.println("Message read");
        }
        catch (Exception e) {

            messagingTemplate.convertAndSendToUser(sender.getUsername(),"/topic/read",e.getMessage());
        }

    }


}
