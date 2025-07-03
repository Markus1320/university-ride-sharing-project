import {Injectable} from '@angular/core';
import {HttpClient} from "@angular/common/http";
import {CarClass} from "../model/CarClass";
import {backendUrl} from "../../environments/environment"
import {getAuthenticationHeader} from "./HeaderHelper";
import {map, Observable} from "rxjs";
import {RideRequest} from "../model/RideRequest";
import {parseUser} from "./UserHelper";
import {RideRequestStatus} from "../model/RideRequestStatus";

@Injectable({
  providedIn: 'root'
})
export class RideRequestServiceService {

  constructor(private http : HttpClient) { }

  createRideRequest(username : string, password : string, start : [number, number], end : [number, number], carClass : CarClass) {
    let header = getAuthenticationHeader(username, password);
    header.set("Content-Type", "application/json");
    const body = {
      startDTO: start,
      endDTO: end,
      carClassDTO: this.carClassToString(carClass)
    };

    return this.http.post(backendUrl + "/api/RideRequest/create", body, {headers: header, responseType: "text"});
  }

  getActive(username : string, password : string) : Observable<RideRequest> {
    const header = getAuthenticationHeader(username, password);
    /*
    return of(Object.assign(new RideRequest(), {
      isActive: true,
      start: [6.811710525158183, 51.10011920431872],
      end: [7.015565, 51.450936],
      carClass: CarClass.MEDIUM
    }));*/

    return this.http.get(backendUrl + "/api/RideRequest/active",
      {headers: header, responseType: "json"})
      .pipe(map((json) => {
      return this.parseRideRequest(json);
    }));
  }

  deleteActive(username : string , password : string) : Observable<any>{
    const header = getAuthenticationHeader(username, password);
    return this.http.delete(backendUrl + "/api/RideRequest/delete", {headers: header, responseType: "text"});
  }

  getRideRequests(username : string, password : string) : Observable<RideRequest[]> {
    const header = getAuthenticationHeader(username, password);
    return this.http.get(backendUrl + "/api/RideRequest/all", {headers: header, responseType: "json"}).pipe(map((json) => {
      let rideRequests : RideRequest[] = [];
      Object.assign(rideRequests, json);

      for(let i = 0; i < rideRequests.length; i++) {
        rideRequests[i] = this.parseRideRequest(rideRequests[i]);
      }

      return rideRequests;
    }));
  }

  carClassToString(carClass : CarClass){
    return carClass == CarClass.SMALL ?
      "SMALL" :
      carClass == CarClass.MEDIUM ? "MEDIUM" :
      "DELUXE";
  }

  parseRideRequest(rideRequestJSON : any) : RideRequest{
    let rideRequest = new RideRequest();
    if(rideRequestJSON == null) return rideRequest;

    Object.assign(rideRequest, rideRequestJSON);

    rideRequest.user = parseUser(rideRequestJSON.userDTO);
    rideRequest.isActive = rideRequestJSON.active;
    rideRequest.start = rideRequestJSON.startDTO;
    rideRequest.end = rideRequestJSON.endDTO;
    rideRequest.stops = rideRequestJSON.stops;

    const carClassString = rideRequestJSON.carClassDTO.toString();
    rideRequest.carClass = carClassString == "SMALL" ?
      CarClass.SMALL :
      carClassString == "MEDIUM" ? CarClass.MEDIUM :
      CarClass.DELUXE;

    const statusString = rideRequestJSON.status.toString();
    rideRequest.status = statusString == "UNAKTIV" ?
      RideRequestStatus.NOTACTIVE :
      statusString == "AKTIV" ? RideRequestStatus.ACTIVE :
      statusString == "ANGENOMMEN" ? RideRequestStatus.ACCEPTED :
      RideRequestStatus.FINISHED;

    console.log(rideRequest.status);
    return rideRequest;
  }

  submitRating(username: string, password: string, rating: number, id: number) {
    return this.http.post(backendUrl + "/api/RideHistory/submitRating?rating=" + rating + "&id=" + id, {}, {
      headers: getAuthenticationHeader(username, password),
      responseType: "text"
    });
  }
}


