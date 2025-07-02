import {User} from "./User";

export interface Message {
  content: string
  date: Date
  id: number
  read: boolean;
  sender: User
}
