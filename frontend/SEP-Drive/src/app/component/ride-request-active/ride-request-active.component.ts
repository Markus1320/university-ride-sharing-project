import {Component, Input, OnInit, output} from '@angular/core';
import {RideRequest} from "../../model/RideRequest";
import {RideRequestServiceService} from "../../service/ride-request-service.service";
import {HttpErrorResponse} from "@angular/common/module.d-CnjH8Dlt";
import {Router} from "@angular/router";
import {RouteServiceService} from "../../service/route-service.service";
import {map} from "rxjs";
import {Route} from "../../model/Route";

@Component({
  selector: 'app-ride-request-active',
  standalone: false,
  templateUrl: './ride-request-active.component.html',
  styleUrl: './ride-request-active.component.css'
})
export class RideRequestActiveComponent implements OnInit{
  @Input() rideRequest : RideRequest = new RideRequest();
  rideRequestDeleted = output<void>();

  route : Route = new Route(null);

  constructor(private router : Router, private rideRequestService : RideRequestServiceService,
              private routeService : RouteServiceService) {
  }

  ngOnInit() {
    this.routeService.getRoute(this.rideRequest.start, this.rideRequest.end).subscribe({
      next: (route) => {
        this.route = route;
      }
    })
  }

  onDeleteButtonClicked(){
    const username = sessionStorage.getItem("username");
    const password = sessionStorage.getItem("password");

    if(!username || !password) return;

    this.rideRequestService.deleteActive(username, password).subscribe({
      next: (msg) => {
        console.log(msg);
        this.rideRequestDeleted.emit();
      },
      error: (error : HttpErrorResponse) => {

      }
    });
  }
}
