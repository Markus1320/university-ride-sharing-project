export interface Message {
  senderUsername: string;
  receiverUsername: string;
  text: string;
  timestamp: Date;
  status: boolean;
}
