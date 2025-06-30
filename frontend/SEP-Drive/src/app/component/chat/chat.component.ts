import { Component, OnInit } from '@angular/core';
import {ChatService} from "../../service/chat-service.service";
import {UserServiceService} from "../../service/user-service.service";
import {Message} from "../../model/Message";
import {User} from "../../model/User";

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
        senderId: 1,
        receiverId: 6,
        text: 'Wer wohnt in der Ananas ganz tief im Meer',
        timestamp: new Date('2024-01-01T10:00:00'),
        status: 'read'
      },
      {
        senderId: 6,
        receiverId: 1,
        text: 'Spongebob!',
        timestamp: new Date('2024-01-01T10:01:00'),
        status: 'read'
      },
      {
        senderId: 1,
        receiverId: 6,
        text: 'Schwammkopf!',
        timestamp: new Date('2024-01-01T10:01:00'),
        status: 'read'
      },
    ],
    "Bob": [
      {
        senderId: 3,
        receiverId: 6,
        text: 'Hello there!',
        timestamp: new Date('2024-01-02T14:30:00'),
        status: 'sent'
      },
      {
        senderId: 6,
        receiverId: 3,
        text: 'General Kenobi',
        timestamp: new Date('2024-01-02T14:30:00'),
        status: 'sent'
      }
    ]
  };
  chatPartners: string[] = [];
  selectedPartner: string | null = null;

  newMessage: string = "";
  editingMessage: Message | null = null;

  constructor(private chatService: ChatService, private userService: UserServiceService) {
  }

  ngOnInit() {
    const username = sessionStorage.getItem("username");
    const password = sessionStorage.getItem("password");

    if(!username || !password) return;

    this.userService.getUserByUsername(username, password, username).subscribe((value: User) => {
      this.user = value;
      console.log("User:")
      console.log(value)
    });

    this.chatPartners = this.user.chatPartners
    this.selectedPartner = this.chatPartners[0]
  }

  selectChat(partner: string) {
    this.selectedPartner = partner
  }

  sendMessage() {
    if(this.editingMessage) {
      this.editingMessage.text = this.newMessage
      this.editingMessage = null
    }
    else {
      const newMsg: Message = {
        senderId: 6,
        receiverId: 999,
        text: this.newMessage,
        timestamp: new Date(),
        status: 'sent'
      }
      this.messages[this.selectedPartner!].push(newMsg);
    }
    this.newMessage = ""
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
