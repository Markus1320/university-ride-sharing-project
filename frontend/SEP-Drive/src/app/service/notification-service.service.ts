import { Injectable } from '@angular/core';
import {Observable, of, Subject} from "rxjs";
import {Client, IMessage} from "@stomp/stompjs";
import { backendUrlWs } from '../../environments/environment';

@Injectable({
  providedIn: 'root'
})
export class NotificationServiceService {

  private newRideRequest : Subject<void> = new Subject<void>();
  private rideRequestDeleted : Subject<void> = new Subject<void>();
  private rideRequestAccepted : Subject<void> = new Subject<void>();
  private newRideOffer : Subject<void> = new Subject<void>();
  private rideOfferAccepted : Subject<void> = new Subject<void>();
  private rideOfferWithdrawn : Subject<void> = new Subject<void>();
  private rideOfferRejected : Subject<void> = new Subject<void>();

  private client : Client | null = null;

  private readonly driverDest = "/topic/driver";
  private readonly userDest = "/user/topic/notifications";

  constructor() {
    const username = sessionStorage.getItem("username");
    const password = sessionStorage.getItem("password");

    if(!username || !password) return;

    this.onLogin();
  }

  public onLogout() {
    if(this.client == null) return;

    this.client.unsubscribe(this.driverDest);
    this.client.unsubscribe(this.userDest);

    this.client.deactivate();
  }

  public onLogin() {
    const username = sessionStorage.getItem("username");
    const password = sessionStorage.getItem("password");

    if(!username || !password) return;

    const credentials = encodeURI(`${username}:${password}`);
    this.client = new Client({
      brokerURL: backendUrlWs + '/ws?' + credentials,
      onConnect: () => {
        console.log("connected");

        this.client?.subscribe(this.driverDest, (message : IMessage) => {
          console.log("Got Message: " + message.body);
          this.onDriverNotification(message);
        });
        this.client?.subscribe(this.userDest, (message : IMessage) => {
          console.log("Got Message: " + message.body);
          this.onUserNotification(message);
        });
      }
    });
    this.client.activate();
  }

  private onDriverNotification(message : IMessage) {
    switch (message.body) {
      case "NEW-RIDEREQUEST": this.newRideRequest.next(); break;
      case "RIDEREQUEST-DELETED": this.rideRequestDeleted.next(); break;
      case "SOME-RIDEREQUEST-ACCEPTED": this.rideRequestAccepted.next(); break;
    }
  }

  private onUserNotification(message : IMessage) {
    switch (message.body) {
      case "NEW-RIDE-OFFER": this.newRideOffer.next(); break;
      case "RIDE-OFFER-ACCEPTED": this.rideOfferAccepted.next(); break;
      case "RIDE-OFFER-WITHDRAWN": this.rideOfferWithdrawn.next(); break;
      case "RIDE-OFFER-REJECTED": this.rideOfferRejected.next(); break;
    }
  }

  getNewRideRequest() : Observable<void> { return this.newRideRequest.asObservable(); }
  getRideRequestDeleted() : Observable<void> { return this.rideRequestDeleted.asObservable(); }
  getRideRequestAccepted() : Observable<void> { return this.rideRequestAccepted.asObservable(); }
  getNewRideOffer() : Observable<void> { return this.newRideOffer.asObservable(); }
  getRideOfferAccepted() : Observable<void> { return this.rideOfferAccepted.asObservable(); }
  getRideOfferWithdrawn() : Observable<void> { return this.rideOfferWithdrawn.asObservable(); }
  getRideOfferRejected() : Observable<void> { return this.rideOfferRejected.asObservable(); }
}
