import { Injectable } from '@angular/core';
import {HttpClient} from "@angular/common/http";
import {Observable, of} from "rxjs";
import {User} from "../model/User";

@Injectable({
  providedIn: 'root'
})
export class UserServiceService {

  constructor(private http: HttpClient) {

  }

  public getUsers() : Observable<User[]> {
    let users: User[] = [];
    users.push(Object.assign(new User(),{
      firstname: "Max",
      lastname: "Mustermann",
      username: "maxmuster",
      email: "musterœgmail.com",
      birthdate: new Date(Date.now()),
      ratingsum: 13,
      ratingcount: 3
    }),
    Object.assign(new User(), {
      firstname: "Erika",
      lastname: "Mustermann",
      username: "erikamuster",
      email: "erikamusterœgmail.com",
      birthdate: new Date(Date.now()),
      ratingsum: 15,
      ratingcount: 3
    }));

    return of(users);
  }
}
