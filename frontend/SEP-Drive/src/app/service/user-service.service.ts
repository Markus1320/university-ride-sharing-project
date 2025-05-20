import {Injectable} from '@angular/core';
import {HttpClient, HttpParams} from "@angular/common/http";
import {map, Observable} from "rxjs";
import {User} from "../model/User";
import {UserRole} from "../model/UserRole";
import {backendUrl} from "../../environments/environment"
import {CarClass} from "../model/CarClass";
import {getAuthenticationHeader} from "./HeaderHelper";

@Injectable({
  providedIn: 'root'
})
export class UserServiceService {

  constructor(private http: HttpClient) {

  }

  public getUser(username: string, password: string, id : number) : Observable<User>{
    return this.http.get(backendUrl + "/api/users/" + id, {headers: getAuthenticationHeader(username, password)}).pipe(map((userJSON : any) => {
        return this.parseUser(userJSON);
      }));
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

  public getUsers(username: string, password: string) : Observable<User[]> {
    return this.http.get<User[]>(backendUrl + "/api/users/all", {headers: getAuthenticationHeader(username, password)}).pipe(map((usersJSON : any) => {
      let users : User[] = [];
      Object.assign(users, usersJSON);
      for(let i = 0; i < users.length; i++){
        users[i] = this.parseUser(users[i]);
      }
      return users;
    }));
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

  public logout(username : string, password : string){
    return this.http.post(backendUrl + '/api/auth/logout', {}, {
      headers: getAuthenticationHeader(username, password), responseType: "text"
    });
  }

  parseUser(userJSON : any) : User
  {
    let user : User = Object.assign(new User(), userJSON);
    user.role = userJSON.role.toString() == 'CUSTOMER' ? UserRole.CUSTOMER : UserRole.DRIVER;
    user.profilePictureURL = "assets/ProfilePictureDummy.png";
    user.birthDate = new Date(userJSON.birthDate);

    if(userJSON.profilePictureFile != ''){
      user.profilePictureURL = userJSON.profilePictureFile;
    }

    if(userJSON.userId){
      user.id = userJSON.userId;
    }

    console.log(userJSON);
    if(user.role == UserRole.DRIVER) {
      user.carClass =
        userJSON.carClass.toString() == "SMALL" ? CarClass.SMALL :
          userJSON.carClass.toString() == "MEDIUM" ? CarClass.MEDIUM :
            CarClass.DELUXE;
    }

    return user;
  }
}
