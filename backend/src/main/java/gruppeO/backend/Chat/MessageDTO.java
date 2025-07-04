package gruppeO.backend.Chat;

import gruppeO.backend.benutzerverwaltung.User;

import java.time.LocalDateTime;

public class MessageDTO {
    private long messageId;
    private String content;
    private long chatRoomid;
    //private User KundeDTO;
    private String sender;
    private boolean read;
    private LocalDateTime date;
    private String receiver;


    public long getMessageId() {
        return messageId;
    }

    public void setMessageId(long messageId) {
        this.messageId = messageId;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public long getChatRoomid() {
        return chatRoomid;
    }

    public void setChatRoomid(long chatRoomid) {
        this.chatRoomid = chatRoomid;
    }

    public String getSender() {
        return sender;
    }

    public void setSender(String sender) {
        this.sender = sender;
    }

    public boolean isRead() {
        return read;
    }

    public void setRead(boolean read) {
        this.read = read;
    }

    public LocalDateTime getDate() {
        return date;
    }

    public void setDate(LocalDateTime date) {
        this.date = date;
    }

    public String getReceiver() {
        return receiver;
    }

    public void setReceiver(String receiver) {
        this.receiver = receiver;
    }
    /*
    public User getKundeDTO() {
        return KundeDTO;
    }

    public void setKundeDTO(User kundeDTO) {
        KundeDTO = kundeDTO;
    }

    public User getFahrerDTO() {
        return FahrerDTO;
    }

    public void setFahrerDTO(User fahrerDTO) {
        FahrerDTO = fahrerDTO;
    }

 */
}
