import {Injectable} from '@angular/core';
import {HttpClient, HttpParams} from "@angular/common/http";
import {map, Observable} from "rxjs";
import {User} from "../model/User";
import {backendUrl} from "../../environments/environment"
import {getAuthenticationHeader} from "./HeaderHelper";
import { parseUser }  from "./UserHelper";

@Injectable({
  providedIn: 'root'
})
export class UserServiceService {

  constructor(private http: HttpClient) {

  }

//Frage Benutzer mit gegebener ID aus dem backend ab
  public getUser(username: string, password: string, id : number) : Observable<User>{
    return this.http.get(backendUrl + "/api/users/" + id, {headers: getAuthenticationHeader(username, password)}).pipe(map((userJSON : any) => {
        return parseUser(userJSON);
      }));
  }

  public getUserByUsername(username : string, password : string, userUsername : string): Observable<User> {
    const header = getAuthenticationHeader(username, password);

    return this.http.get(backendUrl + "/api/users/profile/" + userUsername, {headers: header})
      .pipe(map((json) => {
        return parseUser(json);
      }))
  }

  public getUsers(username: string, password: string) : Observable<User[]> {
    return this.http.get<User[]>(backendUrl + "/api/users/all", {headers: getAuthenticationHeader(username, password)}).pipe(map((usersJSON : any) => {
      let users : User[] = [];
      Object.assign(users, usersJSON);
      for(let i = 0; i < users.length; i++){
        users[i] = parseUser(users[i]);
      }
      return users;
    }));
  }

  public login(username: string, password: string): Observable<User> {
    const body = { username, password };
    return this.http.post<User>(backendUrl + "/api/auth/login", body);
  }

  public authenticate(username: string, otp: string) {
    const body = {username, otp}
    return this.http.post(backendUrl + "/api/auth/verify-otp", body, {
      responseType: 'text'
    });
  }

  public resend(username: string){
    const body = new HttpParams().set('username', username);
    return this.http.post(backendUrl + "/api/auth/send-otp", body, {
      responseType: 'text'
    });
  }

  public register(userData: {
    username: string;
    email: string;
    password: string;
    firstName: string;
    lastName: string;
    birthDate: string;
    userRole: string;
    carClass: string | null;
    profilePictureFile: string | null;
  }){
    return this.http.post(backendUrl + "/api/register", userData, {
      responseType: 'text'
    });
  }

  public deposit(username : string, password : string, userId: string, amount: number) {
    return this.http.post(backendUrl + '/api/account/' + userId + "/deposit", {amount}, {
      headers: getAuthenticationHeader(username, password), responseType: "text"
    });
  }

  public getHistory(username: string, password: string) {
    return this.http.get(backendUrl + '/api/RideHistory/history', {
      headers: getAuthenticationHeader(username, password)
    });
  }

  public logout(username : string, password : string){
    return this.http.post(backendUrl + '/api/auth/logout', {}, {
      headers: getAuthenticationHeader(username, password), responseType: "text"
    });
  }
}
