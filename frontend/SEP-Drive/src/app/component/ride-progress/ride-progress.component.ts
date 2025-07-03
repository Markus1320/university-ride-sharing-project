import { Component } from '@angular/core';
import { RideRequestServiceService } from '../../service/ride-request-service.service';
import { RideRequest } from '../../model/RideRequest';
import { HttpErrorResponse } from '@angular/common/module.d-CnjH8Dlt';
import { RouteServiceService } from '../../service/route-service.service';
import { Route } from '../../model/Route';

@Component({
  selector: 'app-ride-progress',
  standalone: false,
  templateUrl: './ride-progress.component.html',
  styleUrl: './ride-progress.component.css'
})
export class RideProgressComponent {

  private rideRequest : RideRequest = new RideRequest();
  protected hasActive: boolean = false;
  protected currentRoute : Route = new Route(null);

  constructor (private rideRequestService : RideRequestServiceService,
               private routeService : RouteServiceService) {

  }

 ngOnInit() {


    // this.routeService.getTestRoute().subscribe((route) => {this.currentRoute = route;
    // this.hasActive = true; console.log(route);});

      }

  ngAfterViewInit() {
    const username = sessionStorage.getItem("username");
    const password = sessionStorage.getItem("password");

    setTimeout(() => {
    this.rideRequestService.getActive(username!, password!).subscribe({
          next: (rideRequest) => {
            console.log(rideRequest);
            if(rideRequest.isActive) {
              console.log("ngOnInit - hasActive:", this.hasActive); //
              this.rideRequest = rideRequest;
              this.hasActive = true;
              this.routeService.getRoute(this.rideRequest.start, this.rideRequest.end, this.rideRequest.stops).subscribe((route) => {
                  console.log(route)
                  this.currentRoute = route.routeJSON;
                  }
                )
            }
            else {
              this.hasActive = false;
            }
          },
          error: (error : HttpErrorResponse) => {
            console.log(error.error);
          }
        });
    }, 100);
  }
}
