import { Component, Input } from '@angular/core';
import {icon} from "leaflet";
import {RideRequestServiceService} from "../../service/ride-request-service.service";

@Component({
  selector: 'app-rating',
  templateUrl: './rating.component.html',
  styleUrl: './rating.component.css',
  standalone: false,
})
export class RatingComponent {

  @Input("rideRequestId") rideRequestId!: number;
  constructor(private rideRequestService: RideRequestServiceService) {}

  private staricon = icon({
    iconUrl: 'assets/emptyStar.svg',
    iconSize: [41, 41],
    popupAnchor: [1, -34],
  });

  emptyCount = 5
  filledCount = 0

  username = sessionStorage.getItem('username')
  password = sessionStorage.getItem('password')

  success = false

  rate(i: number) {
    this.emptyCount -= i
    this.filledCount += i
  }

  saveRating() {
    console.log("Bewertung: " + this.filledCount)
    this.rideRequestService.submitRating(this.username, this.password, this.filledCount, this.rideRequestId).subscribe(
      {
      next: () => {this.success=true; console.log("Erfolgreich gesendet")},
      error: error => {console.log(error.error)}
      }
    )
  }

}
