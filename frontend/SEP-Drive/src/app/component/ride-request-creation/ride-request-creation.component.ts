import {Component, EventEmitter, OnInit, Output, output} from '@angular/core';
import {RouteServiceService} from "../../service/route-service.service";
import {CarClass, getCarClassPriceFactor} from "../../model/CarClass";
import {RideRequestServiceService} from "../../service/ride-request-service.service";
import {HttpErrorResponse} from "@angular/common/module.d-CnjH8Dlt";
import {RideRequest} from "../../model/RideRequest";
import {PositionSelectionOption} from "../../model/PositionSelectionOption"
import {Route} from "../../model/Route";
import {PositionSelectionData} from "../../model/PositionSelectionData";
import {getDurationString} from "../../model/DurationHelper";

@Component({
  selector: 'app-ride-request-creation',
  standalone: false,
  templateUrl: './ride-request-creation.component.html',
  styleUrl: './ride-request-creation.component.css'
})
export class RideRequestCreationComponent implements OnInit{
  rideRequest : RideRequest = new RideRequest();

  hasValidStart : boolean = false;
  hasValidEnd : boolean = false;

  startErrorMsg : string = '';
  endErrorMsg : string = '';
  routeErrorMsg : string = '';
  creationErrorMsg : string = '';

  currentRoute : Route = new Route(null);
  hasRoute : boolean = false;

  stopsData : {index : number, data: PositionSelectionData}[] = [];

  @Output()
  rideRequestCreated = new EventEmitter<void>();

  protected readonly PointSelectionOption = PositionSelectionOption;

  constructor(private routeService : RouteServiceService,
              private rideRequestService: RideRequestServiceService)
  { }

  ngOnInit() { }

  onStartPositionChanged(coordinates : [number, number])
  {
    this.rideRequest.start = coordinates;
    this.hasValidStart = true;
    this.resetErrors();

    this.checkRoute();
  }

  onStartError(error : string) {
    this.rideRequest.start = [NaN, NaN];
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
    this.rideRequest.end = [NaN, NaN];
    this.hasValidEnd = false;
    this.endErrorMsg = error;
    this.resetErrors();

    this.checkRoute();
  }

  checkRoute()
  {
    if(!this.rideRequest.isValid()) {
      this.currentRoute = new Route(null);
      this.hasRoute = false;
      return;
    }

    this.routeService.getRoute(this.rideRequest.start, this.rideRequest.end, this.rideRequest.stops)
      .subscribe({
        next: (route) => {
          this.currentRoute = route;
          this.hasRoute = true;
        },
        error: (error : HttpErrorResponse) => {
          this.hasRoute = false;
          this.currentRoute = new Route(null);
          this.routeErrorMsg = "Keine Route gefunden!"
          console.log(error.error);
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

  onStopPositionChanged(index : number, coordinates : [number, number]) {
    this.rideRequest.stops[index] = coordinates;
    this.checkRoute();
  }

  onStopPositionError(index : number, error : string) {
    this.rideRequest.stops[index] = [NaN, NaN];
    this.checkRoute();
  }

  onAddStopButtonClicked() {
    this.rideRequest.stops.push([NaN, NaN]);
    this.stopsData.push({index: this.stopsData.length, data: new PositionSelectionData()});
  }

  onDeleteStopButtonClicked(index : number) {
    this.rideRequest.stops = this.rideRequest.stops.filter((value, i, ) => {
      return i != index;
    });
    this.stopsData = this.stopsData.filter((value ) => {
      return value.index != index;
    });

    this.updateIndices();
    this.checkRoute();
  }

  getDistanceString() {
    let rawDistance = this.currentRoute.getDistance();
    let distance = Math.floor(rawDistance * 1000) / 1000;
    return distance.toString().replace('.', ',') + 'km';
  }

  getDurationString() {
    let duration = this.currentRoute.getDuration();

    return getDurationString(duration);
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

  updateIndices() {
    let i = 0;
    for(let stop of this.stopsData) {
      stop.index = i;
      i++;
    }
  }
}
