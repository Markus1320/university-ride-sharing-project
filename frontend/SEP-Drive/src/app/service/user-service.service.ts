import { Injectable } from '@angular/core';
import {HttpClient} from "@angular/common/http";
import {Observable, of} from "rxjs";
import {User} from "../model/User";
import {UserRole} from "../model/UserRole";

@Injectable({
  providedIn: 'root'
})
export class UserServiceService {

  constructor(private http: HttpClient) {

  }

  public getUser(id : number){
    return this.http.get("http://localhost:8080/api/users/" + id);
    /*
    return Object.assign(new User(),{
      firstName: "Max",
      lastName: "Mustermann",
      username: "maxmuster",
      email: "muster@gmail.com",
      birthDate: new Date(Date.now()),
      rating: 4,
      totalRides: 7
    });
     */
  }

  public getUsers() : Observable<User[]> {
    return this.http.get<User[]>("http://localhost:8080/api/users/all");
    /*let users: User[] = [];
    users.push(Object.assign(new User(),{
      firstName: "Max",
      lastName: "Mustermann",
      username: "maxmuster",
      email: "muster@gmail.com",
      birthDate: new Date(Date.now()),
      rating: 4,
      totalRides: 7
    }),
    Object.assign(new User(), {
      firstName: "Erika",
      lastName: "Mustermann",
      username: "erikamuster",
      email: "erikamuster@gmail.com",
      birthDate: new Date(Date.now()),
      rating: 5,
      totalRides: 5
    }),
    Object.assign(new User(), {
      firstName: "Markus",
      lastName: "Tohn",
      username: "markustohn123",
      email: "markus.tohn@gmail.com",
      birthDate: new Date(Date.now()),
      rating: 3,
      totalRides: 10
    }));

    return of(users);
*/
  }

  public login(email: string, password: string) {
    const body = { email, password };
    return this.http.post("http://localhost:8080/api/auth/login", body, {
      responseType: 'text'
    });
  }

  public authenticate(email: string, otp: string) {
    const body = {email, otp}
    return this.http.post("http://localhost:8080/api/auth/verify-otp", body, {
      responseType: 'text'
    });
  }

  public resend(email: string){
    const body = {email}
    console.log(body)
    return this.http.post("http://localhost:8080/api/auth/send-otp", body, {
      responseType: 'text'
    });
  }
}
