import {Component, OnDestroy, OnInit} from '@angular/core';
import { ChatService } from "../../service/chat-service.service";
import { UserServiceService } from "../../service/user-service.service";
import { Client } from "@stomp/stompjs";
import { backendUrlWs } from "../../../environments/environment";
import { Message } from "../../model/Message";
import { User } from "../../model/User";

@Component({
  selector: 'app-chat',
  standalone: false,
  templateUrl: './chat.component.html',
  styleUrl: './chat.component.css'
})

export class ChatComponent implements OnInit, OnDestroy {
  user : User = new User();
  messages: { [chatPartner: string]: Message[] } = {};
  chatPartners: string[] = [];
  selectedPartner: string | null = null;

  client!: Client;
  connected = false;

  newMessage: string = "";
  editingMessage: Message | null = null;

  constructor(private chatService: ChatService, private userService: UserServiceService) {
  }

  ngOnInit() {
    console.log("Chat Komponent initialisiert")
    const username = sessionStorage.getItem("username");
    const password = sessionStorage.getItem("password");

    if(!username || !password) return;

    this.userService.getUserByUsername(username, password, username).subscribe((value: User) => {
      this.user = value;
      console.log("User:")
      console.log(value)
    });

    this.chatService.getMessages(username, password).subscribe((value) => {
      console.log("Vergangene Nachrichten:")
      console.log(value);
      this.messages = value;
      this.chatPartners = Object.keys(this.messages);
      this.selectedPartner = this.chatPartners[0]
      this.connect()
    });
  }

  connect() {
    if(this.connected) return;
    const username = sessionStorage.getItem("username");
    const password = sessionStorage.getItem("password");
    const credentials = encodeURI(`${username}:${password}`)

    this.client = new Client({
      brokerURL: backendUrlWs + "/ws?" + credentials,
      reconnectDelay: -1,
      onConnect: () => {
        console.log('[Chat] WebSocket Verbindung hergestellt');
        this.connected = true;
        // Neue Nachrichten erhalten
        this.client.subscribe('/user/topic/chat/send', message => {
          console.log("Nachricht erhalten:")
          const msg: Message = JSON.parse(message.body);
          console.log(message.body);
          const chatPartner = msg.receiver != this.user.username ? msg.receiver : msg.sender
          this.messages[chatPartner + ":" + msg.chatRoomid].push(msg)
          this.readMessages()
        });
        // Zu bearbeitende Nachrichten erhalten
        this.client.subscribe('/user/topic/chat/edited', message => {
          console.log("Zu bearbeitende Nachricht erhalten:")
          const msg: Message = JSON.parse(message.body);
          console.log(message.body);
          const chatPartner = msg.receiver != this.user.username ? msg.receiver : msg.sender
          const messageList = this.messages[chatPartner + ":" + msg.chatRoomid]
          const index = messageList.findIndex(m => m.messageId === msg.messageId)
          messageList[index].content = msg.content
        });
        // Zu löschende Nachrichten erhalten
        this.client.subscribe('/user/topic/chat/deleted', message => {
          console.log("Nachricht gelöscht:")
          const msg: Message = JSON.parse(message.body);
          console.log(message.body);
          const chatPartner = msg.receiver != this.user.username ? msg.receiver : msg.sender
          const key = chatPartner + ":" + msg.chatRoomid
          this.messages[key] = this.messages[key].filter(
            m => m.messageId !== msg.messageId
          );
        });
        // Nachrichten gelesen
        this.client.subscribe('/user/topic/chat/read', message => {
          console.log("Nachricht gelesen in Chatroom:")
          console.log(message.body);
          const chatRoom = message.body
          const match = this.chatPartners.find(entry => {
            return entry.split(":")[1] === message.body.split(":")[1];
          });
          for (const message of this.messages[match!]) {
            if(message.sender.toLowerCase() == chatRoom.split(":")[0].toLowerCase())
            message.read = true;
          }
          if(match == this.selectedPartner && this.editingMessage) {
            this.newMessage = "";
            this.editingMessage = null;
          }
        });
        // Neuer Chatroom
        this.client.subscribe('/user/topic/chat/offer', message => {
          const key = message.body;
          console.log("Neuer Chatroom:");
          console.log(key);
          this.messages[key] = [];
          this.chatPartners.push(key);
        });
        this.readMessages()
      },
      onStompError: (frame) => {
        console.error('[Chat] Websocket Verbindung fehlerhaft:', frame.headers['message']);
        console.error('Details:', frame.body);
      }
    });

    this.client.activate();
  }

  sendMessage() {
    if(this.newMessage.length > 0){
      // Bearbeitete Nachricht senden
      if(this.editingMessage) {
        const copy = Object.assign({}, this.editingMessage);
        copy.content = this.newMessage
        this.client.publish({
          destination: '/app/chat/edit',
          body: JSON.stringify(copy),
        })
        console.log("Bearbeitete Nachricht gesendet:")
        console.log(copy)
        this.editingMessage = null
      }
      // Neue Nachricht senden
      else {
        const newMsg: Message = {
          chatRoomid: Number(this.selectedPartner!.split(":")[1]),
          content: this.newMessage,
          date: new Date(),
          messageId: 0,
          read: false,
          sender: this.user.username,
          receiver: this.selectedPartner!.split(":")[0],
        }
        this.client.publish({
          destination: '/app/chat/send',
          body: JSON.stringify(newMsg),
        })
        console.log("Nachricht gesendet:")
        console.log(newMsg)
      }
      this.newMessage = ""
    }
  }

  editMessage(msg: Message) {
    this.newMessage = msg.content;
    this.editingMessage = msg;
  }

  deleteMessage(msg: Message) {
    console.log("Nachricht löschen:")
    console.log(msg)
    this.client.publish({
      destination: '/app/chat/delete',
      body: JSON.stringify(msg),
    })
  }

  readMessages() {
    console.log("Nachrichten lesen in:")
    console.log(this.selectedPartner)
    const chatRoomid = Number(this.selectedPartner!.split(":")[1])
    this.client.publish({
      destination: '/app/chat/read',
      body: JSON.stringify(chatRoomid),
    })
  }

  selectChat(partner: string) {
    this.selectedPartner = partner
    this.readMessages()
  }

  async ngOnDestroy() {
    if (this.client && this.client.active) {
      await this.client.deactivate();
      this.connected = false;
      console.log("[Chat] Websocket Verbindung geschlossen");
    }
  }
}
