import {User} from "./User";

export interface Message {
  chatRoomid: number
  content: string
  date: Date
  messageId: number
  read: boolean
  sender: string
  receiver: string
}
