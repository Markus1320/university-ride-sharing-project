import {Component, OnInit} from '@angular/core';
import {RouteServiceService} from "../../service/route-service.service";
import {RideRequestServiceService} from "../../service/ride-request-service.service";
import {RideRequest} from "../../model/RideRequest";
import {RouteChangedEvent} from "../../event/RouteChangedEvent";
import {HttpErrorResponse} from "@angular/common/module.d-CnjH8Dlt";
import {UserServiceService} from "../../service/user-service.service";
import {User} from "../../model/User";
import {UserRole} from "../../model/UserRole";
import {RideRequestStatus} from "../../model/RideRequestStatus";

enum State {
  LOADING,
  CREATION,
  SELECTION,
  OFFERS,
  ACTIVE
}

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
  currentState : State = State.LOADING;

  currentRoute : any = null;

  constructor(private routeService : RouteServiceService, private rideRequestService : RideRequestServiceService,
              private userService : UserServiceService) {
  }

  ngOnInit() {
    this.routeService.getTestRoute().subscribe((route) => this.currentRoute = route);
    this.checkActive();
  }

  checkActive(){
    const username = sessionStorage.getItem("username");
    const password = sessionStorage.getItem("password");
    const id = sessionStorage.getItem("id") as number | null;

    if(!username || !password || !id){
      this.currentState = State.LOADING;
      this.hasActive = false;
      return;
    }

    this.userService.getUser(username, password, id).subscribe({
      next: (user : User) => {
        this.rideRequestService.getActive(username, password).subscribe({
          next: (rideRequest) => {
            if(rideRequest.status == RideRequestStatus.ACTIVE) {
              this.hasActive = true;
              this.currentState = user.role == UserRole.CUSTOMER ? State.OFFERS : State.LOADING;
              this.rideRequest = rideRequest;
              this.onRouteChanged(new RouteChangedEvent(this.rideRequest.start, this.rideRequest.end));
            }
            else if(rideRequest.status == RideRequestStatus.ACCEPTED) {
              this.hasActive = true;
              this.currentState = State.ACTIVE;
            }
            else {
              this.hasActive = false;
              this.currentState = user.role == UserRole.CUSTOMER ? State.CREATION : State.SELECTION;
              this.routeService.getTestRoute().subscribe((route) => this.currentRoute = route);
            }
          },
          error: (error : HttpErrorResponse) => {
            console.log(error.error);
            this.currentRoute = user.role == UserRole.CUSTOMER ? State.CREATION : State.SELECTION;
          }
        });
      },
      error: () => this.currentState = State.CREATION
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

  protected readonly State = State;
}
