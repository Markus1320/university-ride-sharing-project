export interface Message {
  senderId: number;
  receiverId: number;
  text: string;
  timestamp: Date;
  status: 'sent' | 'read';
}
