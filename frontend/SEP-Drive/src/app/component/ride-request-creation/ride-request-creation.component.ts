import {Component, Input, OnInit, output} from '@angular/core';
import {RouteServiceService} from "../../service/route-service.service";
import {Address} from "../../model/Address";
import {CarClass, getCarClassPriceFactor} from "../../model/CarClass";
import {RideRequestServiceService} from "../../service/ride-request-service.service";
import {HttpErrorResponse} from "@angular/common/module.d-CnjH8Dlt";
import {RideRequest} from "../../model/RideRequest";
import {RouteChangedEvent} from "../../event/RouteChangedEvent";
import {PointSelectionOption} from "../../model/PointSelectionOption"
import {PointOfInterest} from "../../model/PointOfInterest";
import {Route} from "../../model/Route";

@Component({
  selector: 'app-ride-request-creation',
  standalone: false,
  templateUrl: './ride-request-creation.component.html',
  styleUrl: './ride-request-creation.component.css'
})
export class RideRequestCreationComponent implements OnInit{
  currentStartSelectionOption : PointSelectionOption = PointSelectionOption.currentPosition;
  currentEndSelectionOption : PointSelectionOption = PointSelectionOption.address;

  startAddress : Address = new Address();
  endAddress : Address = new Address();

  pois : Map<string, PointOfInterest> = new Map<string, PointOfInterest>();
  currentStartPoi : string = '';
  currentEndPoi : string = '';

  rideRequest : RideRequest = new RideRequest();

  hasValidStart : boolean = false;
  hasValidEnd : boolean = false;

  errorMsg : string = '';

  currentRoute : Route = new Route(null);
  hasRoute : boolean = false;
  routeChanged = output<RouteChangedEvent>();

  rideRequestCreated = output<void>();

  protected readonly PointSelectionOption = PointSelectionOption;

  constructor(private routeService : RouteServiceService,
              private rideRequestService: RideRequestServiceService) {
  }

  ngOnInit() {
    this.routeService.getPOIs().subscribe({
      next:
        (value) => {
          this.registerPOIs(value);
        },
      error:
        (error : HttpErrorResponse) => {
          this.registerPOIs(this.routeService.getDefaultPOIs());
        }
    });

    this.checkStart();
    this.checkEnd();
  }

  checkStart()
  {
    console.log(this.hasValidStart);
    console.log(this.hasValidEnd);
    console.log(this.hasRoute);
    switch (this.currentStartSelectionOption)
    {
      case PointSelectionOption.currentPosition:
      {
        navigator.geolocation.getCurrentPosition((position) => {
          this.rideRequest.start = [position.coords.longitude, position.coords.latitude];
          this.hasValidStart = true;
          this.checkRoute();
        }, () =>
        {
          this.hasValidStart = false;
          this.checkRoute();
        });
        break;
      }
      case PointSelectionOption.address:
      {
        if(!this.startAddress.isValid()) {
          this.hasValidStart = false;
          this.checkRoute();
          return;
        }

        this.routeService.getAddressCoordinates(this.startAddress).subscribe((value) => {
          if(value.features.length == 0)
          {
            this.hasValidStart = false;
            this.checkRoute();
            return;
          }

          this.rideRequest.start = value.features[0].geometry.coordinates;
          this.hasValidStart = true;
          this.checkRoute();
        });
        break;
      }
      case PointSelectionOption.coordinates:
      {
        this.hasValidStart = true;
        this.checkRoute();
        break;
      }
      case PointSelectionOption.poi:
      {
        let poi = this.pois.get(this.currentStartPoi);
        if(poi == undefined)
        {
          this.hasValidStart = false;
          this.checkRoute();
          break;
        }

        this.rideRequest.start = poi.coordinates;
        this.hasValidStart = true;
        this.checkRoute();
      }
    }
  }

  checkEnd()
  {
    switch (this.currentEndSelectionOption)
    {
      case PointSelectionOption.address:
      {
        if(!this.endAddress.isValid()) {
          this.hasValidEnd = false;
          this.checkRoute();
          return;
        }

        this.routeService.getAddressCoordinates(this.endAddress).subscribe((value) => {
          if(value.features.length == 0)
          {
            this.hasValidEnd = false;
            this.checkRoute();
            return;
          }

          this.rideRequest.end = value.features[0].geometry.coordinates;
          this.hasValidEnd = true;
          this.checkRoute();
        });
        break;
      }
      case PointSelectionOption.coordinates:
      {
        this.hasValidEnd = true;
        this.checkRoute();
        break;
      }
      case PointSelectionOption.poi:
      {
        let poi = this.pois.get(this.currentEndPoi);
        if(poi == undefined)
        {
          this.hasValidEnd = false;
          this.checkRoute();
          break;
        }

        this.rideRequest.end = poi.coordinates;
        this.hasValidEnd = true;
        this.checkRoute();
      }
    }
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
        }
      });
  }

  getStartOptions()
  {
    return Object.values(PointSelectionOption);
  }

  getEndOptions()
  {
    return Object.values(PointSelectionOption).filter((option) =>
      option != PointSelectionOption.currentPosition);
  }

  getPOIs()
  {
    return Array.from(this.pois.keys());
  }

  getCarClasses()
  {
    return Object.values(CarClass);
  }

  registerPOIs(value : any)
  {
    if(value.features.length == 0) console.log('No POIs');
    for(let feature of value.features)
    {
      if(!feature.properties.osm_tags) return;

      let poi = new PointOfInterest();
      poi.coordinates = feature.geometry.coordinates;
      poi.name = feature.properties.osm_tags.name;

      this.pois.set(poi.name, poi);
    }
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
          this.errorMsg = value.error;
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
}
