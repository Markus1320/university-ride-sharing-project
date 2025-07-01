import { Injectable } from '@angular/core';
import {HttpClient, HttpParams} from "@angular/common/http";
import {backendUrl} from "../../environments/environment"
import {getAuthenticationHeader} from "./HeaderHelper";

@Injectable({
  providedIn: 'root'
})
export class ChatService {

  constructor(private http: HttpClient) {}

  public getMessages(username: string, password: string) {
    return this.http.get(backendUrl + "/api/ChatRoom/getAll", {headers: getAuthenticationHeader(username, password)})
  }

}
