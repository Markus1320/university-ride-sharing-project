import { Component, EventEmitter, Input, Output } from '@angular/core';
import { FahrsimServiceService, recalculateResponse } from '../../service/fahrsim-service.service';
import { CdkDrag, CdkDragDrop, CdkDropList, moveItemInArray } from '@angular/cdk/drag-drop';
import { Position } from 'geojson';
import { PositionSelectionOption } from '../../model/PositionSelectionOption';
import { UserRole } from '../../model/UserRole';
import { Waypoint } from '../../model/Waypoint';


@Component({
  selector: 'app-fahrsim-live-change',
  standalone: false,
  templateUrl: './fahrsim-live-change.component.html',
  styleUrl: './fahrsim-live-change.component.css'
})
export class FahrsimLiveChangeComponent {
  protected waypoints: Waypoint[] = [];
  protected recalculateResponse!: recalculateResponse;

  protected areWaypointsLoaded: boolean = false;
  protected disableRecalculate: boolean = false;
  protected routeErrorMsg: String = "";

  constructor(private fahrsimService: FahrsimServiceService) {
  }

  ngAfterViewInit() {

    this.getWaypoints();
  }

  getWaypoints() {
    this.fahrsimService.getRemainingWaypointCoords().subscribe({
      next: (waypoints) => {
        this.waypoints = waypoints.map((coord) => { return { coord: coord } });
        this.areWaypointsLoaded = true;
      },
      error: (error) => { this.routeErrorMsg = error.error }
    })
  }

  drop(event: CdkDragDrop<Position[]>) {
    moveItemInArray(this.waypoints, event.previousIndex + 1, event.currentIndex + 1);
  }

  deleteStop(index: number) {
    this.waypoints.splice(index, 1);
  }

  buttonRecalculateRoute() {
    this.disableRecalculate = true;
    this.fahrsimService.recalculateRoute(this.waypoints.map((waypoint) => { return waypoint.coord })).subscribe({
      next: (response: recalculateResponse) => {
        this.routeErrorMsg = "Route neu-berechnet!";
        this.recalculateResponse = response;
        console.log(this.recalculateResponse);
        this.disableRecalculate = false;
      },
      error: (error) => {
        this.routeErrorMsg = error.error;
        console.log(error.error);
        this.disableRecalculate = false;
      }
    }
    )
  }

  //Insertion
  protected readonly PointSelectionOption = PositionSelectionOption;
  stopCoordToBeInserted!: Waypoint;
  hasValidStop: boolean = false;
  stopErrorMsg: string = '';

  addStop() {
    const found = this.waypoints.find(element => (element.coord[0] === this.stopCoordToBeInserted.coord[0]) && (element.coord[1] === this.stopCoordToBeInserted.coord[1]));
    if (found) {
      this.stopErrorMsg = "Zwischenstopp existiert bereits!";
      this.hasValidStop = false;
      return;
    }
    this.waypoints.splice(this.waypoints.length - 1, 0, this.stopCoordToBeInserted);
  }
  onStopError(error: string) {
    this.hasValidStop = false;
    this.stopErrorMsg = error;
  }

  onStopEntered(coordinates: [number, number]) {
    this.stopCoordToBeInserted = { coord: [...coordinates] };
    this.hasValidStop = true;
    this.stopErrorMsg = '';
  }

  onStopEnteredLabel(label: string) {
    this.stopCoordToBeInserted.label = label;
  }

  endCoordToBeInserted!: Waypoint;
  hasValidEnd: boolean = false;
  endErrorMsg: string = '';

  onEndError(error: string) {
    this.hasValidEnd = false;
    this.endErrorMsg = error;
  }

  onEndEntered(coordinates: [number, number]) {
    this.endCoordToBeInserted = { coord: [...coordinates] };
    this.hasValidEnd = true;
    this.endErrorMsg = '';
  }

  onEndEnteredLabel(label: string) {
    this.endCoordToBeInserted.label = label;
  }

  changeEnd() {
    let currentEnd = this.waypoints[this.waypoints.length - 1];
    if (this.endCoordToBeInserted.coord[0] === currentEnd.coord[0] && this.endCoordToBeInserted.coord[1] === currentEnd.coord[1]) {
      this.endErrorMsg = "Ziel ist identisch!";
      this.hasValidEnd = false;
      return;
    }

    this.waypoints[this.waypoints.length - 1] = this.endCoordToBeInserted;
  }

  getDistanceString() {
    let rawDistance = this.recalculateResponse.distance;
    let distance = Math.floor(rawDistance) / 1000;
    return distance.toString().replace('.', ',') + 'km';
  }

  getDurationString() {
    let duration = this.recalculateResponse.duration;

    let inMins = duration / 60;
    let inHours = inMins / 60;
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
    let rawPrice = this.recalculateResponse.price;
    let price = Math.floor(rawPrice * 100) / 100;

    return (price + "€").replace('.', ',');
  }

}
