import { Injectable } from '@angular/core';
import { HttpClient } from "@angular/common/http";
import { backendUrl} from "../../environments/environment"
import { getAuthenticationHeader } from "./HeaderHelper";
import { Message } from "../model/Message";


@Injectable({
  providedIn: 'root'
})
export class ChatService {

  constructor(private http: HttpClient) {}

  public getMessages(username: string, password: string) {
    return this.http.get<Record<string, Message[]>>(backendUrl + "/api/ChatRoom/getAll", {headers: getAuthenticationHeader(username, password)})
  }

}
