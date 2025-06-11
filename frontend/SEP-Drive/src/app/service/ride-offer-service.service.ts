import {Injectable} from '@angular/core';
import {HttpClient} from "@angular/common/http";
import {map, Observable} from "rxjs";
import {RideOffer} from "../model/RideOffer";
import {getAuthenticationHeader} from "./HeaderHelper";
import {backendUrl} from "../../environments/environment";
import {parseUser} from "./UserHelper";
import {OfferStatus} from "../model/OfferStatus";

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

  public getOffers(username : string, password : string, requestId : number) : Observable<RideOffer[]> {
    const header = getAuthenticationHeader(username, password);

    return this.http.get(backendUrl + "/api/offer/by-ride-request?rideRequestId=" + requestId, {headers: header, responseType:"json"})
      .pipe(map((json : any) => {
        let offers : RideOffer[] = [];
        Object.assign(offers, json);
        console.log(json);
        for(let i : number = 0; i < offers.length; i++) {
          offers[i] = this.parseOffer(offers[i]);
        }

        return offers;
      }));
  }

  public acceptOffer(username : string, password : string, offerId : number) : Observable<any> {
    const header = getAuthenticationHeader(username, password);

    return this.http.post(backendUrl + "/api/offer/accept?offerId=" + offerId, {}, {headers: header});
  }

  public rejectOffer(username : string, password : string, offerId : number) : Observable<any> {
    const header = getAuthenticationHeader(username, password);

    return this.http.post(backendUrl + "/api/offer/reject?offerId=" + offerId, {}, {headers: header});
  }

  private parseOffer(offerJSON : any) : RideOffer {
    let offer : RideOffer = new RideOffer();

    Object.assign(offer, offerJSON);
    offer.id = offerJSON.offerId;
    offer.driver = parseUser(offerJSON.driver);

    const statusString : string = offerJSON.status.toString();
    console.log(statusString);
    offer.status = statusString == "PENDING" ? OfferStatus.PENDING : statusString == "ACCEPTED" ? OfferStatus.ACCEPTED : OfferStatus.REJECTED;
    return offer;
  }
}
