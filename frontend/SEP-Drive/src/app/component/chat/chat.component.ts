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

    this.chatService.getMessages(username, password).subscribe((value: any) => {
      console.log("Vergangene Nachrichten:")
      console.log(value);
      this.messages = value;
      this.chatPartners = Object.keys(this.messages);
      this.selectedPartner = this.chatPartners[0]
    });

    this.connect()
  }

  connect() {
    if(this.connected) return;
    const username = sessionStorage.getItem("username");
    const password = sessionStorage.getItem("password");
    const credentials = encodeURI(`${username}:${password}`)

    this.client = new Client({
      brokerURL: backendUrlWs + "/ws?" + credentials,
      reconnectDelay: 5000,
      onConnect: () => {
        console.log('[Chat] WebSocket Verbindung hergestellt');
        this.connected = true;

        this.client.subscribe('/user/topic/chat', message => {
          console.log("Nachricht erhalten:")
          console.log(message.body);
          const msg: Message = JSON.parse(message.body);
          this.messages[msg.receiver + ":" + msg.chatRoomid].push(msg)
        });

        this.client.subscribe('/user/topic/chat/deleted', message => {
          console.log("Nachricht gelöscht:")
          console.log(message.body);
          const msg: Message = JSON.parse(message.body);
          this.messages[msg.receiver + ":" + msg.chatRoomid] = this.messages[msg.receiver + ":" + msg.chatRoomid].filter(
            m => m !== msg
          );
        });
      },
      onStompError: (frame) => {
        console.error('[Chat] Websocket Verbindung fehlerhaft:', frame.headers['message']);
        console.error('Details:', frame.body);
      }
    });

    this.client.activate();
  }

  selectChat(partner: string) {
    this.selectedPartner = partner
  }

  private onMessageReceived({ body }: { body: string }) {
    const msg: Message = JSON.parse(body);
    console.log('Nachricht empfangen:', msg);
  }

  sendMessage() {
    if(this.newMessage.length > 0){
      if(this.editingMessage) {
        this.editingMessage.content = this.newMessage
        this.editingMessage = null
      }
      else {
        const newMsg: Message = {
          chatRoomid: Number(this.selectedPartner?.split(":")[1]),
          content: this.newMessage,
          date: new Date(),
          id: 0,
          read: false,
          sender: this.user.username,
          receiver: this.selectedPartner!.split(":")[0],
        }
        this.client.publish({
          destination: '/app/chat',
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
    //this.messages[this.selectedPartner!] = this.messages[this.selectedPartner!].filter(
    //  m => m !== msg
    //);
    console.log("Nachricht löschen:")
    console.log(msg)
    this.client.publish({
      destination: '/app/chat/deleted',
      body: JSON.stringify(msg),
    })
  }

  async ngOnDestroy() {
    if (this.client && this.client.active) {
      await this.client.deactivate();
      this.connected = false;
      console.log("[Chat] Websocket Verbindung geschlossen");
    }
  }
}
