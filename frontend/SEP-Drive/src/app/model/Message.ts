import {User} from "./User";

export interface Message {
  chatRoomid: number
  content: string
  date: Date
  id: number
  read: boolean
  sender: string
  receiver: string
}
