import {Component, OnInit} from '@angular/core';
import {RouteServiceService} from "../../service/route-service.service";
import {RideRequestServiceService} from "../../service/ride-request-service.service";
import {RideRequest} from "../../model/RideRequest";
import {RouteChangedEvent} from "../../event/RouteChangedEvent";
import {HttpErrorResponse} from "@angular/common/module.d-CnjH8Dlt";

@Component({
  selector: 'app-ride-request',
  standalone: false,
  templateUrl: './ride-request.component.html',
  styleUrl: './ride-request.component.css'
})
export class RideRequestComponent implements OnInit{
  hasActive : boolean = false;
  rideRequest : RideRequest = new RideRequest();
  hasRoute : boolean = false;

  currentRoute : any = null;

  constructor(private routeService : RouteServiceService, private rideRequestService : RideRequestServiceService) {
  }

  ngOnInit() {
    this.routeService.getTestRoute().subscribe((route) => this.currentRoute = route);
    this.checkActive();
  }

  checkActive(){
    const username = sessionStorage.getItem("username");
    const password = sessionStorage.getItem("password");

    if(!username || !password){
      this.hasActive = false;
      return;
    }

    this.rideRequestService.getActive(username, password).subscribe({
      next: (rideRequest) => {
        console.log(rideRequest);
        if(rideRequest.isActive) {
          this.hasActive = true;
          this.rideRequest = rideRequest;
          this.onRouteChanged(new RouteChangedEvent(this.rideRequest.start, this.rideRequest.end));
        }
        else {
          this.hasActive = false;
          this.routeService.getTestRoute().subscribe((route) => this.currentRoute = route);
        }
      },
      error: (error : HttpErrorResponse) => console.log(error.status)
    });
  }

  onRouteChanged(routeChanged : RouteChangedEvent){
    this.routeService.getRoute(routeChanged.start, routeChanged.end)
      .subscribe({
        next: (route) => {
          this.currentRoute = route;
          this.hasRoute = true;
        },
        error: (error : HttpErrorResponse) => {
          this.hasRoute = false;
        }
      });
  }
}
