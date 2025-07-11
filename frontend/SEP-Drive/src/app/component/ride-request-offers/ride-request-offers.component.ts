import { Component, EventEmitter, Input, OnInit, Output, output } from '@angular/core';
import { RideRequest } from "../../model/RideRequest";
import { RideOffer } from "../../model/RideOffer";
import { RideOfferServiceService } from "../../service/ride-offer-service.service";
import { HttpErrorResponse } from "@angular/common/module.d-CnjH8Dlt";
import { OfferStatus } from "../../model/OfferStatus";
import { RideRequestServiceService } from "../../service/ride-request-service.service";
import { NotificationServiceService } from "../../service/notification-service.service";

enum SortOption {
  USERNAME = "Nutzername",
  RATING = "Bewertung",
  TOTALRIDES = "Fahrten",
  TOTALDISTANCE = "Distanz"
}

@Component({
  selector: 'app-ride-request-offers',
  standalone: false,
  templateUrl: './ride-request-offers.component.html',
  styleUrl: './ride-request-offers.component.css'
})
export class RideRequestOffersComponent implements OnInit {

  @Input()
  rideRequest: RideRequest = new RideRequest();
  offers: RideOffer[] = [];
  @Output()
  offerAccepted = new EventEmitter<void>();
  @Output()
  rideRequestDeleted = new EventEmitter<void>();
  currentSelectedOffer: RideOffer | null = null;
  currentSortOption: SortOption = SortOption.USERNAME;
  isAsc: boolean = false;

  constructor(private offerService: RideOfferServiceService, private rideRequestService: RideRequestServiceService, private notificationService: NotificationServiceService) {
  }

  ngOnInit(): void {
    this.getOffers();
    this.notificationService.getNewRideOffer().subscribe(this.onNewOffer.bind(this));
    this.notificationService.getRideOfferWithdrawn().subscribe(this.onOfferWithdrawn.bind(this));
  }

  acceptOffer() {

    const username = sessionStorage.getItem("username");
    const password = sessionStorage.getItem("password");

    if (!username || !password) return;
    if (this.currentSelectedOffer == null) return;

    this.offerService.acceptOffer(username, password, this.currentSelectedOffer.id).subscribe({
      next: (value) => {
        this.offerAccepted.emit();
      },
      error: (error: HttpErrorResponse) => {
        console.log(error.error);
      }
    })
  }

  rejectOffer() {

    const username = sessionStorage.getItem("username");
    const password = sessionStorage.getItem("password");

    if (!username || !password) return;
    if (this.currentSelectedOffer == null) return;

    this.offerService.rejectOffer(username, password, this.currentSelectedOffer.id).subscribe({
      next: (value) => {
        this.getOffers();
      },
      error: (error: HttpErrorResponse) => {
        console.log(error.error);
      }
    })
  }

  getOffers() {

    const username = sessionStorage.getItem("username");
    const password = sessionStorage.getItem("password");

    if (!username || !password) return;

    console.log(this.rideRequest);

    this.offerService.getOffers(username, password, this.rideRequest.id).subscribe({
      next: (value: RideOffer[]) => {
        this.offers = value.filter((offer: RideOffer) => offer.status == OfferStatus.PENDING);
        if (this.offers.find((rideOffer: RideOffer) => rideOffer.id == this.currentSelectedOffer?.id)
          == undefined) {
          this.currentSelectedOffer = null;
        }
      },
      error: (error: HttpErrorResponse) => {
        console.log(error.error);
      }
    });
  }

  sortRideRequests(sortOptionString: string) {
    const sortOption = sortOptionString as SortOption;

    if (this.currentSortOption == sortOption) {
      this.isAsc = !this.isAsc;
    } else {
      this.isAsc = true;
      this.currentSortOption = sortOption;
    }

    switch (sortOption) {
      case SortOption.USERNAME: {
        this.offers.sort((a, b) => {
          if (this.isAsc)
            return this.compare(a.driver.username, b.driver.username);

          return this.compare(b.driver.username, a.driver.username);
        })
        break;
      }

      case SortOption.RATING: {
        this.offers.sort((a, b) => {
          if (this.isAsc)
            return this.compare(a.id, b.id);

          return this.compare(b.id, a.id);
        })
        break;
      }
      case SortOption.TOTALRIDES: {
        this.offers.sort((a, b) => {
          if (this.isAsc)
            return this.compare(a.driver.totalRides, b.driver.totalRides);

          return this.compare(b.driver.totalRides, a.driver.totalRides);
        })
        break;
      }
      case SortOption.TOTALDISTANCE: {
        this.offers.sort((a, b) => {
          if (this.isAsc)
            return this.compare(a.driver.totalDistance, b.driver.totalDistance);

          return this.compare(b.driver.totalDistance, a.driver.totalDistance);
        })
        break;
      }
    }
  }

  getSortSymbol(searchOption: string): string {
    if (this.currentSortOption == searchOption) {
      return this.isAsc ? "↑" : "↓";
    }
    return "↑";
  }

  onOfferClicked(offer: RideOffer) {
    this.currentSelectedOffer = offer;
  }

  getSortOptions() {
    return Object.values(this.SortOption);
  }

  deleteRideRequest() {
    const username = sessionStorage.getItem("username");
    const password = sessionStorage.getItem("password");

    if (!username || !password) return;

    this.rideRequestService.deleteActive(username, password).subscribe({
      next: (value) => {
        this.rideRequestDeleted.emit();
      },
      error: (error: HttpErrorResponse) => {
        console.log(error.error);
      }
    });
  }

  compare(a: any, b: any): number {
    return a > b ? 1 : a < b ? -1 : 0;
  }

  getDistanceString(distance: number) {
    return (distance / 1000).toString().replace(".", ",") + "km";
  }

  onNewOffer() {
    this.getOffers();
  }

  onOfferWithdrawn() {
    this.getOffers();
  }

  protected readonly SortOption = SortOption;
}
