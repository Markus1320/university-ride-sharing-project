import {Component, OnInit} from '@angular/core';
import {RideRequest} from "../../model/RideRequest";
import {CarClass} from "../../model/CarClass";
import {PositionSelectionOption} from "../../model/PositionSelectionOption";
import {Address} from "../../model/Address";
import {PointOfInterest} from "../../model/PointOfInterest";
import {HttpErrorResponse} from "@angular/common/module.d-CnjH8Dlt";
import {RouteServiceService} from "../../service/route-service.service";
import {User} from "../../model/User";

enum SearchOption {
  ID,
  CREATIONDATE,
  DISTANCE,
  NAME,
  RATING,
  CARCLASS
}

@Component({
  selector: 'app-ride-request-selection',
  standalone: false,
  templateUrl: './ride-request-selection.component.html',
  styleUrl: './ride-request-selection.component.css'
})
export class RideRequestSelectionComponent implements OnInit {

  rideRequests: RideRequest[] = [];
  currentStartSelectionOption: PositionSelectionOption = PositionSelectionOption.CURRENTPOSITION;
  startAddress: Address = new Address();
  pois : Map<string, PointOfInterest> = new Map<string, PointOfInterest>();
  currentStartPoi : string = "";
  coordinates : [number, number] = [0, 0];
  currentSelectedRideRequest : RideRequest | null = null;
  currentSearchOption : SearchOption = SearchOption.ID;
  isAsc : boolean = false;
  startPosition : [number, number] = [NaN, NaN];

  constructor(private routeService : RouteServiceService) {
  }

  ngOnInit() {

    const username = sessionStorage.getItem("username");
    const password = sessionStorage.getItem("password");

    if(!username || !password) return;

    //TODO Fahrtanfragen vom Backend abfragen
    this.rideRequests = [
      Object.assign(new RideRequest(), {
        id: 1,
        creationDate: new Date('2023-01-02T15:30:00'),
        start: [5,6],
        end: [6,7],
        carClass: CarClass.MEDIUM,
        isActive: true,
        user: Object.assign(new User(), {
          firstName: "Erika",
          lastName: "Mustermann",
          rating: 2.5
        })
      }),
      Object.assign(new RideRequest(), {
        id: 2,
        creationDate: new Date('2023-01-01T10:00:00'),
        start: [3,4],
        end: [7,9],
        carClass: CarClass.DELUXE,
        isActive: true,
        user: Object.assign(new User(), {
          firstName: "Max",
          lastName: "Mustermann",
          rating: 2.4
        })
      }),
    ]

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
    this.sortRideRequests(this.currentSearchOption);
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

  getPOIs() {
    return this.pois.keys();
  }

  getStartOptions() {
    return Object.values(PositionSelectionOption);
  }

  updateStart() {
    console.log(this.startAddress.city);
  }

  onRideRequestClicked(rideRequest : RideRequest) {
    console.log(rideRequest.user.firstName);
    this.currentSelectedRideRequest = rideRequest;
  }

  sortRideRequests(searchOption : SearchOption) {
    if (this.currentSearchOption == searchOption) {
      this.isAsc = !this.isAsc;
    } else {
      this.isAsc = true;
      this.currentSearchOption = searchOption;
    }

    switch (searchOption) {
      case SearchOption.ID: {
        this.rideRequests.sort((a, b) => {
          if(this.isAsc)
            return this.compare(a.id, b.id);

          return this.compare(b.id, a.id);
        })
        break;
      }
      case SearchOption.CREATIONDATE: {
        this.rideRequests.sort((a, b) => {
          if(this.isAsc)
            return this.compare(a.creationDate, b.creationDate);

          return this.compare(b.creationDate, a.creationDate);
        })
        break;
      }
      case SearchOption.DISTANCE: {
        this.rideRequests.sort((a, b) => {
          if(this.isAsc)
            return this.compare(this.getDistance(a), this.getDistance(b));

          return this.compare(this.getDistance(b), this.getDistance(a));
        })
        break;
      }
      case SearchOption.NAME: {
        this.rideRequests.sort((a, b) => {
          if(this.isAsc)
            return a.user.getName().localeCompare(b.user.getName());

          return b.user.getName().localeCompare(a.user.getName());
        })
        break;
      }
      case SearchOption.RATING: {
        this.rideRequests.sort((a, b) => {
          if(this.isAsc)
            return this.compare(a.user.rating, b.user.rating);
          return this.compare(b.user.rating, a.user.rating);
        })

        break;
      }
      case SearchOption.CARCLASS: {
        this.rideRequests.sort((a, b) => {
          if(this.isAsc)
            return this.compare(this.getCarClassValue(a.carClass), this.getCarClassValue(b.carClass));
          return this.compare(this.getCarClassValue(b.carClass), this.getCarClassValue(a.carClass));
        })

        break;
      }
    }
  }

  compare(a : any, b : any) : number {
    return a > b ? 1 : a < b ? -1 : 0;
  }

  getSortSymbol(searchOption : SearchOption): string {
    if(this.currentSearchOption == searchOption) {
      return this.isAsc ? "↑" : "↓";
    }
    return "↑";
  }

  getDistance(rideRequest : RideRequest) : string {
    if(isNaN(this.startPosition[0])) {
      return "/";
    }
    let rawDistance : number = this.routeService.getDistance(this.startPosition, rideRequest.start);
    rawDistance = Math.floor(rawDistance*1000);
    let distance = rawDistance / 1000;
    return distance.toString() + "km";
  }

  getCarClassValue(carClass : CarClass) : number {
    switch (carClass) {
      case CarClass.SMALL: return 0;
      case CarClass.MEDIUM: return 1;
      case CarClass.DELUXE: return 2;
    }
  }

  onPositionChanged(coordinates : [number, number]) {
    this.startPosition = coordinates;
  }

  onPositionError(message : string) {
    this.startPosition = [NaN, NaN];
  }

  canRequest() : boolean {
    return this.currentSelectedRideRequest != null && !isNaN(this.startPosition[0]);
  }



  protected readonly PointSelectionOption = PositionSelectionOption;
  protected readonly SearchOption = SearchOption;
}


