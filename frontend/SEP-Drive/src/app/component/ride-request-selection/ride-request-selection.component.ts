import {Component, EventEmitter, OnInit, Output, output} from '@angular/core';
import {RideRequest} from "../../model/RideRequest";
import {CarClass} from "../../model/CarClass";
import {RouteServiceService} from "../../service/route-service.service";
import {RideRequestServiceService} from "../../service/ride-request-service.service";
import {HttpErrorResponse} from "@angular/common/module.d-CnjH8Dlt";
import {RideOfferServiceService} from "../../service/ride-offer-service.service";
import {RideOffer} from "../../model/RideOffer";
import {Route} from "../../model/Route";
import {NotificationServiceService} from "../../service/notification-service.service";
import {RideRequestStatus} from "../../model/RideRequestStatus";

enum SortOption {
  ID = "ID",
  CREATIONDATE = "Erstellungsdatum",
  DISTANCE = "Distanz",
  NAME = "Name",
  RATING = "Bewertung",
  CARCLASS = "Fahrzeugklasse"
}

@Component({
  selector: 'app-ride-request-selection',
  standalone: false,
  templateUrl: './ride-request-selection.component.html',
  styleUrl: './ride-request-selection.component.css'
})
export class RideRequestSelectionComponent implements OnInit {

  rideRequests: RideRequest[] = [];
  currentSelectedRideRequest : RideRequest | null = null;
  currentSortOption : SortOption = SortOption.ID;
  isAsc : boolean = false;
  startPosition : [number, number] = [NaN, NaN];
  currentOffer : RideOffer | null = null;
  currentRoute : Route = new Route(null);
  positionErrorMsg : string = "";
  offerErrorMsg : string = "";

  @Output()
  offerAccepted = new EventEmitter<void>();

  constructor(private routeService : RouteServiceService, private rideRequestService : RideRequestServiceService, private offerService : RideOfferServiceService, private notificationService : NotificationServiceService) {
  }

  ngOnInit() {
    this.getRideRequests();
    this.notificationService.getNewRideRequest().subscribe(this.onNewRideRequest.bind(this));
    this.notificationService.getRideRequestDeleted().subscribe(this.onRideRequestDeleted.bind(this));
    this.notificationService.getRideOfferAccepted().subscribe(this.onOfferAccepted.bind(this));
    this.notificationService.getRideOfferRejected().subscribe(this.onOfferRejected.bind(this));
  }

  getRideRequests() {
    const username = sessionStorage.getItem("username");
    const password = sessionStorage.getItem("password");

    if(!username || !password) return;

    this.rideRequestService.getRideRequests(username, password).subscribe({
      next: (rideRequests : RideRequest[]) => {
        this.rideRequests = rideRequests;
        this.sortRideRequests(this.currentSortOption);
        this.getCurrentOffer();
      },

      error: (error : HttpErrorResponse) => {
        console.log(error.error);
      }
    });
  }

  getCurrentOffer() {
    const username = sessionStorage.getItem("username");
    const password = sessionStorage.getItem("password");

    if(!username || !password) return;

    this.offerService.getCurrentOffer(username, password).subscribe({
      next: (value) => {
        this.currentOffer = value;

        const rideRequest = this.rideRequests.find((rideRequest) => {
          return rideRequest.id == value.rideRequestId;
        });
        if(rideRequest == undefined) {
          this.currentSelectedRideRequest = null;
          return;
        }
        this.currentSelectedRideRequest = rideRequest;
      },
      error: (value) => {
        this.currentOffer = null;
      }
    });
  }

  onRideRequestClicked(rideRequest : RideRequest) {
    if(this.isRideRequestDisabled(rideRequest)) return;

    this.currentSelectedRideRequest = rideRequest;
    this.getRoute();
  }

  getRoute() {
    if(isNaN(this.startPosition[0]) || this.currentSelectedRideRequest == null) {
      this.currentRoute = new Route(null);
      return;
    }
    this.routeService.getRoute(this.startPosition, this.currentSelectedRideRequest.start).subscribe({
      next: (value: Route) => {
        this.currentRoute = value;
      },
      error: () => this.currentRoute = new Route(null)
    });
  }

  sortRideRequests(sortOptionString : string) {
    const sortOption = sortOptionString as SortOption;

    if (this.currentSortOption == sortOption) {
      this.isAsc = !this.isAsc;
    } else {
      this.isAsc = true;
      this.currentSortOption = sortOption;
    }

    switch (sortOption) {
      case SortOption.ID: {
        this.rideRequests.sort((a, b) => {
          if(this.isAsc)
            return this.compare(a.id, b.id);

          return this.compare(b.id, a.id);
        })
        break;
      }
      case SortOption.CREATIONDATE: {
        this.rideRequests.sort((a, b) => {
          if(this.isAsc)
            return this.compare(a.creationDate, b.creationDate);

          return this.compare(b.creationDate, a.creationDate);
        })
        break;
      }
      case SortOption.DISTANCE: {
        this.rideRequests.sort((a, b) => {
          if(this.isAsc)
            return this.compare(this.getDistance(a), this.getDistance(b));

          return this.compare(this.getDistance(b), this.getDistance(a));
        })
        break;
      }
      case SortOption.NAME: {
        this.rideRequests.sort((a, b) => {
          if(this.isAsc)
            return a.user.getName().localeCompare(b.user.getName());

          return b.user.getName().localeCompare(a.user.getName());
        })
        break;
      }
      case SortOption.RATING: {
        this.rideRequests.sort((a, b) => {
          if(this.isAsc)
            return this.compare(a.user.rating, b.user.rating);
          return this.compare(b.user.rating, a.user.rating);
        })

        break;
      }
      case SortOption.CARCLASS: {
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

  getSortSymbol(searchOption : string): string {
    if(this.currentSortOption == searchOption) {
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
    return distance.toString().replace(".", ",") + "km";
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
    this.positionErrorMsg = "";
    this.getRoute();
  }

  onPositionError(message : string) {
    this.startPosition = [NaN, NaN];
    this.positionErrorMsg = message;
    this.getRoute();
  }

  canOffer() : boolean {
    return this.currentSelectedRideRequest != null && !isNaN(this.startPosition[0]);
  }

  sendOffer() {
    if(this.currentSelectedRideRequest == null) return;
    const username = sessionStorage.getItem("username");
    const password = sessionStorage.getItem("password");

    if(!username || !password) return;

    const id: number = this.currentSelectedRideRequest.id;

    this.offerService.sendOffer(username, password, id).subscribe({
      next: (offer) => {
        this.currentOffer = offer;
        this.offerErrorMsg = "";
      },
      error: (error : HttpErrorResponse) => {
        this.offerErrorMsg = error.error;
      }
    });
  }

  withdrawOffer() {

    if(this.currentOffer == null) return;

    const username = sessionStorage.getItem("username");
    const password = sessionStorage.getItem("password");

    if(!username || !password) return;

    const id: number = this.currentOffer.id;

    this.offerService.withdrawOffer(username, password, id).subscribe({
      next: (value) => {
        this.currentOffer = null;
        this.offerErrorMsg = "";
      },
      error: (value : HttpErrorResponse) => {
        this.offerErrorMsg = value.error;
      }
    });
  }

  isRideRequestDisabled(rideRequest : RideRequest): boolean {
    return this.currentOffer != null && this.currentSelectedRideRequest != rideRequest;
  }

  getSortOptions() {
    return Object.values(this.SortOption);
  }

  onNewRideRequest() {
    this.getRideRequests();
  }

  onRideRequestDeleted() {
    this.getRideRequests();
  }

  onOfferAccepted() {
    const username = sessionStorage.getItem("username");
    const password = sessionStorage.getItem("password");

    if(!username || !password) return;

    this.rideRequestService.getActive(username, password).subscribe((rideRequest) => {
      if(rideRequest.status == RideRequestStatus.ACCEPTED) this.offerAccepted.emit();
    });
  }

  onOfferRejected() {
    this.getRideRequests();
  }

  getDateString(date : Date) : string {
    const dateFormatter = new Intl.DateTimeFormat("de-DE");
    const timeFormatter = new Intl.DateTimeFormat("de-DE", {
      hour: "2-digit",
      minute: "2-digit",
      hour12: false
    });

    return dateFormatter.format(date) + " " + timeFormatter.format(date);
  }

  protected readonly SortOption = SortOption;
}


