import { Injectable } from '@angular/core';
import {HttpClient, HttpHeaders} from "@angular/common/http";
import {CarClass} from "../model/CarClass";
import {backendUrl} from "../../environments/environment"

@Injectable({
  providedIn: 'root'
})
export class RideRequestServiceService {

  constructor(private http : HttpClient) { }

  createRideRequest(id : number, start : [number, number], end : [number, number], carClass : CarClass)
  {
    let header = new HttpHeaders({
      'Content-Type': 'application/json'
    });


    this.http.post(backendUrl + "/api/RideRequest/create", {
      userId: id,
      start: start,
      end: end,
      carClass: carClass
    }, {headers: header}).subscribe(() => console.log('Test'));
  }

  getActive(id : number)
  {
    this.http.get(backendUrl + "/api/RideRequest/active").subscribe((value) => console.log('Test'))
  }
}
