import { Component, EventEmitter, Input, Output } from '@angular/core';
import { FahrsimServiceService } from '../../service/fahrsim-service.service';
import { CdkDrag, CdkDragDrop, CdkDropList, moveItemInArray } from '@angular/cdk/drag-drop';
import { Position } from 'geojson';

@Component({
  selector: 'app-fahrsim-live-change',
  standalone: false,
  templateUrl: './fahrsim-live-change.component.html',
  styleUrl: './fahrsim-live-change.component.css'
})
export class FahrsimLiveChangeComponent {
  waypoints: [number, number][] = [];
  stops!: [number, number][];

  protected disableRecalculate: boolean = false;
  protected infoMessage: String = ""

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
      },
      error: (error) => { this.infoMessage = error.error }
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
      next: () => { this.infoMessage = "Route neu-berechnet!"; this.disableRecalculate = false; },
      error: (error) => {
        this.infoMessage = error.error;
        console.log(error.error);
        this.disableRecalculate = false;
      }
    }
    )
  }

}
