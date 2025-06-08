import { Component } from '@angular/core';
import {icon} from "leaflet";

@Component({
  selector: 'app-rating',
  templateUrl: './rating.component.html',
  styleUrl: './rating.component.css',
  standalone: false,
})
export class RatingComponent {

  private staricon = icon({
    iconUrl: 'assets/emptyStar.svg',
    iconSize: [41, 41],
    popupAnchor: [1, -34],
  });

  emptyCount = 5
  filledCount = 0

  userID = sessionStorage.getItem("id")

  rate(i: number) {
    this.emptyCount -= i
    this.filledCount += i
  }

  saveRating() {
    console.log(this.userID)
    console.log(this.filledCount)
  }

}
