import { Component, OnInit } from '@angular/core';
import {ChatService} from "../../service/chat-service.service";
import {UserServiceService} from "../../service/user-service.service";
import { Client, IMessage } from "@stomp/stompjs";
import { backendUrlWs } from "../../../environments/environment";
import { Message } from "../../model/Message";
import { User } from "../../model/User";

@Component({
  selector: 'app-chat',
  standalone: false,
  templateUrl: './chat.component.html',
  styleUrl: './chat.component.css'
})
export class ChatComponent implements OnInit {
  user : User = new User();
  messages: { [chatPartner: string]: Message[] } = {
    "Max": [
      {
        senderUsername: "Max",
        receiverUsername: "Lisa",
        text: 'Wer wohnt in der Ananas ganz tief im Meer',
        timestamp: new Date('2024-01-01T10:00:00'),
        status: true
      },
      {
        senderUsername: "Max",
        receiverUsername: "Lisa",
        text: 'Spongebob!',
        timestamp: new Date('2024-01-01T10:01:00'),
        status: true
      },
      {
        senderUsername: "Lisa",
        receiverUsername: "Max",
        text: 'Schwammkopf!',
        timestamp: new Date('2024-01-01T10:01:00'),
        status: false
      },
    ],
    "Bob": [
      {
        senderUsername: "Bob",
        receiverUsername: "Lisa",
        text: 'Hello there!',
        timestamp: new Date('2024-01-02T14:30:00'),
        status: false
      },
      {
        senderUsername: "Lisa",
        receiverUsername: "Bob",
        text: 'General Kenobi',
        timestamp: new Date('2024-01-02T14:30:00'),
        status: true
      }
    ]
  };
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
      console.log(value)
    });

    this.chatPartners = Object.keys(this.messages);
    this.selectedPartner = this.chatPartners[0]

    //this.connect()
  }

  selectChat(partner: string) {
    this.selectedPartner = partner
  }

  connect() {
    if(this.connected) return;
    const username = sessionStorage.getItem("username");
    const password = sessionStorage.getItem("password");
    const credentials = encodeURI(`${username}:${password}`)

    this.client = new Client({
      brokerURL: backendUrlWs + "/ws?" + credentials,
      reconnectDelay: 0,
      onConnect: () => {
        console.log('[ChatService] Verbunden');
        this.connected = true;

        this.client.subscribe('/test', this.onMessageReceived.bind(this));
      },
      onStompError: (frame) => {
        console.error('[ChatService] Fehler:', frame.headers['message']);
        console.error('Details:', frame.body);
      }
    });

    this.client.activate();
  }

  private onMessageReceived(frame: IMessage) {
    const msg: Message = JSON.parse(frame.body);
    console.log('Nachricht empfangen:', msg);
  }

  sendMessage() {
    if(this.newMessage.length > 0){
      if(this.editingMessage) {
        this.editingMessage.text = this.newMessage
        this.editingMessage = null
      }
      else {
        const newMsg: Message = {
          senderUsername: this.user.username,
          receiverUsername: this.selectedPartner!,
          text: this.newMessage,
          timestamp: new Date(),
          status: false
        }
        this.messages[this.selectedPartner!].push(newMsg);
        console.log(newMsg)
      }
      this.newMessage = ""
    }
  }

  editMessage(msg: Message) {
    this.newMessage = msg.text;
    this.editingMessage = msg;
  }

  deleteMessage(msg: Message) {
    this.messages[this.selectedPartner!] = this.messages[this.selectedPartner!].filter(
      m => m !== msg
    );
  }
}
