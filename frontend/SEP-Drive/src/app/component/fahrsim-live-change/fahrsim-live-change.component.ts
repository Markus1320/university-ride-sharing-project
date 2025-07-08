import { Component, EventEmitter, Input, Output } from '@angular/core';
import { FahrsimServiceService } from '../../service/fahrsim-service.service';
import { CdkDrag, CdkDragDrop, CdkDropList, moveItemInArray } from '@angular/cdk/drag-drop';
import { Position } from 'geojson';
import { PositionSelectionOption } from '../../model/PositionSelectionOption';
import { UserRole } from '../../model/UserRole';

@Component({
  selector: 'app-fahrsim-live-change',
  standalone: false,
  templateUrl: './fahrsim-live-change.component.html',
  styleUrl: './fahrsim-live-change.component.css'
})
export class FahrsimLiveChangeComponent {
  waypoints: [number, number][] = [];
  stops!: [number, number][];

  protected areWaypointsLoaded: boolean = false;
  protected disableRecalculate: boolean = false;
  protected routeErrorMsg: String = ""

  constructor(private fahrsimService: FahrsimServiceService) {
  }

  ngAfterViewInit() {
    this.getWaypoints();
  }

  getWaypoints() {
    this.fahrsimService.getRemainingWaypointCoords().subscribe({
      next: (waypoints) => {
        this.waypoints = waypoints;
        this.stops = [];
        for (let i = 1; i < waypoints.length - 1; i++) {
          this.stops.push(waypoints[i]);
        }
        this.areWaypointsLoaded = true;
      },
      error: (error) => { this.routeErrorMsg = error.error }
    })
  }

  drop(event: CdkDragDrop<Position[]>) {
    moveItemInArray(this.stops, event.previousIndex, event.currentIndex);
    this.waypoints = [this.waypoints[0], ...this.stops, this.waypoints[this.waypoints.length - 1]];
    console.log(this.waypoints);
  }

  deleteStop(index: number) {
    this.stops.splice(index, 1);
    this.waypoints.splice(index + 1, 1);
  }

  buttonRecalculateRoute() {
    this.disableRecalculate = true;
    this.fahrsimService.recalculateRoute(this.waypoints).subscribe({
      next: () => { this.routeErrorMsg = "Route neu-berechnet!"; this.disableRecalculate = false; },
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
  stopCoordToBeInserted!: [number, number];
  hasValidStop: boolean = false;
  stopErrorMsg: string = '';

  addStop() {
    const found = this.waypoints.find(element => (element[0] === this.stopCoordToBeInserted[0]) && (element[1] === this.stopCoordToBeInserted[1]));
    if (found) {
      console.log("found" + found)
      console.log(this.waypoints)
      this.stopErrorMsg = "Zwischenstopp existiert bereits!";
      this.hasValidStop = false;
      return;
    }
    this.stops.push(this.stopCoordToBeInserted);
    this.waypoints.splice(this.waypoints.length - 1, 0, this.stopCoordToBeInserted);
  }
  onStopError(error: string) {
    this.hasValidStop = false;
    this.stopErrorMsg = error;
  }

  onStopEntered(coordinates: [number, number]) {
    console.log(this.stopCoordToBeInserted)
    this.stopCoordToBeInserted = [...coordinates];
    this.hasValidStop = true;
    this.stopErrorMsg = '';
  }

  endCoordToBeInserted!: [number, number];
  hasValidEnd: boolean = false;
  endErrorMsg: string = '';

  onEndError(error: string) {
    this.hasValidEnd = false;
    this.endErrorMsg = error;
  }

  onEndEntered(coordinates: [number, number]) {
    this.endCoordToBeInserted = [...coordinates];
    this.hasValidEnd = true;
    this.endErrorMsg = '';
  }

  changeEnd() {
    let currentEnd = this.waypoints[this.waypoints.length - 1];
    if (this.endCoordToBeInserted[0] == currentEnd[0] && this.endCoordToBeInserted[1] == currentEnd[1]) {
      this.endErrorMsg = "Ziel ist identisch!";
      this.hasValidEnd = false;
      return;
    }

    this.waypoints[this.waypoints.length - 1] = this.endCoordToBeInserted;
  }
}
