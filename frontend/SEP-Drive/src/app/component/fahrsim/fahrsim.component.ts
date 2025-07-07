import { Component, EventEmitter, Input, Output } from '@angular/core';
import { LatLngTuple, Map, Marker, Point, icon, marker } from 'leaflet';
import { Position } from 'geojson';
import { Client } from '@stomp/stompjs';
import { backendUrlWs } from '../../../environments/environment';
import { CdkDrag, CdkDragDrop, CdkDropList, moveItemInArray } from '@angular/cdk/drag-drop';
import { FahrsimServiceService } from '../../service/fahrsim-service.service';
@Component({
  selector: 'app-fahrsim',
  standalone: false,
  templateUrl: './fahrsim.component.html',
  styleUrl: './fahrsim.component.css'
})
export class FahrsimComponent {
  @Input() map!: Map;
  @Input() routeCoords!: Position[];
  waypoints: [number, number][] = [];
  stops!: [number, number][];

  @Output() routeChanged = new EventEmitter();
  protected isSimFinished: boolean = false;
  protected isSimRunning: boolean = false;
  protected isSimPaused: boolean = false;

  protected simSpeed: number = 50;

  protected disableRecalculate: boolean = false;
  protected rideRequestId: number = NaN;
  private carIcon = icon({
    iconUrl: 'assets/car-svgrepo-com.svg',
    iconSize: [41, 41],
    popupAnchor: [1, -34],
  });

  private carMarker!: Marker;

  private message: String = ""
  protected infoMessage: String = ""

  private client!: Client;

  constructor(private fahrsimService: FahrsimServiceService) {
  }


  ngAfterViewInit() {
    this.carMarker = marker([this.routeCoords[0][1], this.routeCoords[0][0]], { icon: this.carIcon, opacity: 0 })
    this.carMarker.addTo(this.map);

    const username = sessionStorage.getItem("username");
    const password = sessionStorage.getItem("password");
    const credentials = encodeURI(`${username}:${password}`)

    this.client = new Client({
      brokerURL: backendUrlWs + '/ws?' + credentials,
      onConnect: () => {
        this.client.subscribe('/user/topic/listen', message => {
          console.log(`Received: ${message.body}`);
          this.parse(message.body);
          this.message = message.body;
        }
        );
        this.client.publish({ destination: '/app/send', body: 'REGISTER' });
      },
    });
    this.client.activate();
  }

  onSliderChange(event: any) {
    let speed: number = event.target.value;
    this.client.publish({ destination: '/app/send', body: 'SPEED:' + speed });
    console.log("yes speed")
  }

  startSim() {

    if (this.isSimPaused && this.isSimRunning) {
      this.isSimPaused = false;
      return;
    }

    this.isSimRunning = true;

    this.carMarker.setOpacity(1);

  }

  pauseSim() {
    this.isSimPaused = true;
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

  sleep(ms: number) {
    return new Promise(resolve => setTimeout(resolve, ms));
  }

  buttonStartSim() {
    this.client.publish({ destination: '/app/send', body: 'START' });
  }

  buttonPauseSim() {
    this.client.publish({ destination: '/app/send', body: 'PAUSE' });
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
  parse(message: String) {
    if (message === "START") {
      this.startSim();
    }
    else if (message === "PAUSE") {
      this.pauseSim();
    }
    else if (message === "UPDATE-ROUTE") {
      this.routeChanged.emit();
    }

    else if (message.startsWith("UPDATE:")) {
      let coords = message.split(":");
      let lng: number = +coords[1];
      let lat: number = +coords[2]
      this.updateMap(lat, lng);
    }
    else if (message.startsWith("SPEED:")) {
      let split = message.split(":");
      let speed = +split[1];
      this.simSpeed = speed;
    }
    else if (message.startsWith("FINISHED:")) {

      let split = message.split(":");
      let id = +split[1];
      this.rideRequestId = id;
      this.isSimFinished = true;
    }
    else {
      this.infoMessage = message;
    }
  }

  updateMap(lat: number, lng: number) {

    let coord: LatLngTuple = [lat, lng];
    this.carMarker.setLatLng(coord);
    this.map.setView(coord);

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
}
