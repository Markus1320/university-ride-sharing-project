import {Component, Input, OnInit, output} from '@angular/core';
import {RouteServiceService} from "../../service/route-service.service";
import {Address} from "../../model/Address";
import {CarClass, getCarClassPriceFactor} from "../../model/CarClass";
import {RideRequestServiceService} from "../../service/ride-request-service.service";
import {HttpErrorResponse} from "@angular/common/module.d-CnjH8Dlt";
import {RideRequest} from "../../model/RideRequest";
import {RouteChangedEvent} from "../../event/RouteChangedEvent";
import {PositionSelectionOption} from "../../model/PositionSelectionOption"
import {PointOfInterest} from "../../model/PointOfInterest";
import {Route} from "../../model/Route";

@Component({
  selector: 'app-ride-request-creation',
  standalone: false,
  templateUrl: './ride-request-creation.component.html',
  styleUrl: './ride-request-creation.component.css'
})
export class RideRequestCreationComponent implements OnInit{
  pois : Map<string, PointOfInterest> = new Map<string, PointOfInterest>();

  rideRequest : RideRequest = new RideRequest();

  hasValidStart : boolean = false;
  hasValidEnd : boolean = false;

  startErrorMsg : string = '';
  endErrorMsg : string = '';
  routeErrorMsg : string = '';
  creationErrorMsg : string = '';

  currentRoute : Route = new Route(null);
  hasRoute : boolean = false;

  rideRequestCreated = output<void>();

  protected readonly PointSelectionOption = PositionSelectionOption;

  constructor(private routeService : RouteServiceService,
              private rideRequestService: RideRequestServiceService) {
  }

  ngOnInit() {
  }

  onStartPositionChanged(coordinates : [number, number])
  {
    this.rideRequest.start = coordinates;
    this.hasValidStart = true;
    this.resetErrors();

    this.checkRoute();
  }

  onStartError(error : string) {
    this.hasValidStart = false;
    this.startErrorMsg = error;
    this.resetErrors();

    this.checkRoute();
  }

  onEndPositionChanged(coordinates : [number, number]) {
    this.rideRequest.end = coordinates;
    this.hasValidEnd = true;
    this.resetErrors();

    this.checkRoute();
  }

  onEndError(error : string) {
    this.hasValidEnd = false;
    this.endErrorMsg = error;
    this.resetErrors();

    this.checkRoute();
  }

  checkRoute()
  {
    if(!this.hasValidStart || !this.hasValidEnd) {
      this.currentRoute = new Route(null);
      this.hasRoute = false;
      return;
    }

    this.routeService.getRoute(this.rideRequest.start, this.rideRequest.end)
      .subscribe({
        next: (route) => {
          this.currentRoute = route;
          console.log(route);
          this.hasRoute = true;
        },
        error: (error : HttpErrorResponse) => {
          this.hasRoute = false;
          this.currentRoute = new Route(null);
          this.routeErrorMsg = "Keine Route gefunden!"
          console.log(error.error)
        }
      });
  }

  getCarClasses()
  {
    return Object.values(CarClass);
  }

  onCreateButtonClicked()
  {
    const username = sessionStorage.getItem("username");
    const password = sessionStorage.getItem("password");

    if(!username || !password) return;

    console.log("Start Coordinates: " + this.rideRequest.start[0] + ", " + this.rideRequest.start[1]);
    console.log("End Coordinates: " + this.rideRequest.end[0] + ", " + this.rideRequest.end[1]);
    console.log("Car Class: " + this.rideRequest.carClass);

    this.rideRequestService.createRideRequest(username, password, this.rideRequest.start, this.rideRequest.end, this.rideRequest.carClass)
      .subscribe({
        next: (value) => {
          console.log(value);
          this.rideRequestCreated.emit();
        },
        error: (value : HttpErrorResponse) => {
          this.creationErrorMsg = value.error;
        }
      });
  }

  getDistanceString() {
    let rawDistance = this.currentRoute.getDistance();
    let distance = Math.floor(rawDistance * 1000) / 1000;
    return distance.toString().replace('.', ',') + 'km';
  }

  getDurationString() {
    let duration = this.currentRoute.getDuration();

    let inMins = duration / 60;
    let inHours =  inMins / 60;
    let inDays = inHours / 24;

    let days = Math.floor(inDays);
    let hours = (inDays - days) * 24;
    let roundedHours = Math.floor(hours);
    let mins = (hours - roundedHours) * 60;
    let roundedMins = Math.floor(mins);
    let seconds = Math.floor((mins - roundedMins) * 60);

    let daysString = days > 0 ? (days + "d, ") : "";
    let hoursString = roundedHours > 0 ? (roundedHours + "h, ") : "";
    let minsString = roundedMins > 0 ? (roundedMins + "min, ") : "";

    return daysString + hoursString + minsString + seconds + "s";
  }

  getPriceString() {
    let priceFactor = getCarClassPriceFactor(this.rideRequest.carClass);
    let rawPrice = this.currentRoute.getDistance() * priceFactor;
    let price = Math.floor(rawPrice * 100) / 100;

    return (price + "€").replace('.', ',');
  }

  resetErrors() {
    this.creationErrorMsg = '';
    this.routeErrorMsg = '';
  }
}
