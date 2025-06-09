import { Injectable } from '@angular/core';
import {HttpClient} from "@angular/common/http";
import {map, Observable} from "rxjs";
import {RideOffer} from "../model/RideOffer";
import {getAuthenticationHeader} from "./HeaderHelper";
import {backendUrl} from "../../environments/environment";

@Injectable({
  providedIn: 'root'
})
export class RideOfferServiceService {

  constructor(private http : HttpClient) { }

  public sendOffer(username : string, password : string, rideRequestId : number) : Observable<RideOffer> {
    const header = getAuthenticationHeader(username, password);

    return this.http.post(backendUrl + "/api/offer/create?rideRequestId=" + rideRequestId, {}, {headers: header, responseType: "json"})
      .pipe(map((offerJSON : any) => {
        return this.parseOffer(offerJSON);
      }));
  }

  public withdrawOffer(username : string, password : string, offerId : number) : Observable<string> {
    const header = getAuthenticationHeader(username, password);

    return this.http.delete(backendUrl + "/api/offer/withdraw?offerId=" + offerId, {
      headers: header,
      responseType: "text"
    });
  }

  private parseOffer(offerJSON : any) : RideOffer {
    let offer : RideOffer = new RideOffer();

    Object.assign(offer, offerJSON);
    offer.id = offerJSON.offerId;

    return offer;
  }
}
