package gruppeO.backend.Chat;

import gruppeO.backend.benutzerverwaltung.Role;
import gruppeO.backend.benutzerverwaltung.User;
import gruppeO.backend.benutzerverwaltung.UserService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Controller;

import java.security.Principal;
import java.util.Optional;

@Controller
public class MessageController {
private final MessageService messageService;
private static final Logger logger = LoggerFactory.getLogger(MessageController.class);
private final UserService Userservice;
private final SimpMessagingTemplate messagingTemplate;
public MessageController(MessageService messageService,UserService Userservice, SimpMessagingTemplate messagingTemplate) {
    this.messageService = messageService;
    this.Userservice = Userservice;
    this.messagingTemplate = messagingTemplate;
}
  @MessageMapping("/chat")

    public void send (@Payload MessageDTO message, Principal principal ) {
    Optional<User> senderOpt=this.Userservice.getUserByUsername(principal.getName());
    System.out.println("Ist im Controller");
    if(senderOpt.isPresent()) {
        try{
          User sender=senderOpt.get();
          messageService.sendMessage(message);
          String tosend=messageService.findUser(sender.getUsername(),message);
         /*if(sender.getRole()== Role.CUSTOMER){
              tosend=message.getChatRoom().getFahrer().getUsername();
          }else{
              tosend=message.getChatRoom().getKunde().getUsername();
          }

          */

            System.out.println("Username:"+tosend);
          messagingTemplate.convertAndSendToUser(tosend,"/topic/chat",message);
          System.out.println("Message sent");
          messagingTemplate.convertAndSendToUser(sender.getUsername(),"/topic/chat",message);
        }
        catch(Exception e){
            logger.error(e.getMessage());
        }
    }


    }
    /*
    @MessageMapping("/test")
    public void sendtest (@Payload Message message, Principal principal ){
        Optional<User> senderOpt=this.Userservice.getUserByUsername(principal.getName());
        if(senderOpt.isPresent()) {
            try{
                User sender=senderOpt.get();
                String tosend=messageService.findUser(sender,message);
                messagingTemplate.convertAndSendToUser(tosend,"/test",message);
            }
            catch(Exception e){
            logger.error(e.getMessage());}
        }

    }

     */

 @MessageMapping("/chat/edit")
    public void edited(@Payload MessageDTO messageedit, Principal principal) {
    Optional<User> senderOpt=this.Userservice.getUserByUsername(principal.getName());
    if(senderOpt.isPresent()) {
      try{
          User sender=senderOpt.get();
          messageService.editMessage(messageedit);
          String tosend=messageService.findUser(sender.getUsername(),messageedit);
          messagingTemplate.convertAndSendToUser(sender.getUsername(),"/chat/edited",messageedit);
          messagingTemplate.convertAndSendToUser(tosend,"/topic/chat/edited",messageedit);
      }
      catch(Exception e){
          logger.error(e.getMessage());
      }
    }

    }

    @MessageMapping("/chat/delete")
    public void delete(@Payload MessageDTO messagedelete, Principal principal) {
    Optional<User> senderOpt=this.Userservice.getUserByUsername(principal.getName());
    if(senderOpt.isPresent()) {
        try {
            User sender = senderOpt.get();
            messageService.deleteMessage(messagedelete);
            String tosend = messageService.findUser(sender.getUsername(), messagedelete);
            messagingTemplate.convertAndSendToUser(sender.getUsername(),"/chat/deleted",messagedelete);
            messagingTemplate.convertAndSendToUser(tosend, "/topic/chat/deleted", messagedelete);
        }
        catch(Exception e){
            logger.error(e.getMessage());
        }
    }

    }



}
