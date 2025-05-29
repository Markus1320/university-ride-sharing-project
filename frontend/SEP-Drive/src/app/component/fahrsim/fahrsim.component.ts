import { Component, Input } from '@angular/core';
import { LatLngTuple, Map, Marker, Point, icon, marker } from 'leaflet';
import {Position} from 'geojson';

@Component({
  selector: 'app-fahrsim',
  standalone: false,
  templateUrl: './fahrsim.component.html',
  styleUrl: './fahrsim.component.css'
})
export class FahrsimComponent {
  @Input() map!: Map;
  @Input() routeCoords!: Position[];

  protected isSimRunning: boolean = false;
  protected isSimPaused: boolean = false;
  protected simSpeed: number = 100;

  private carIcon = icon({
      iconUrl: 'assets/car-svgrepo-com.svg',
      iconSize: [41, 41],
      popupAnchor: [1, -34],
    });

  private carMarker!: Marker;

  ngAfterViewInit() {
    this.carMarker = marker([this.routeCoords[0][1], this.routeCoords[0][0]], {icon: this.carIcon, opacity: 0})
    this.carMarker.addTo(this.map);
  }

  onSliderChange(event: any) {
    this.simSpeed = 200*(1 - (event.target.value / 100));
  }

  async startSim() {

    if (this.isSimPaused && this.isSimRunning) {
      this.isSimPaused = false;
      return;
    }

    this.isSimRunning = true;

    this.carMarker.setOpacity(1);

    for(let point of this.routeCoords) {

      while(this.isSimPaused) {
        await this.sleep(this.simSpeed);
      }

      let coord: LatLngTuple = [point[1], point[0]];
      this.carMarker.setLatLng(coord);
      this.map.setView(coord);

      await this.sleep(this.simSpeed);
    }

    this.isSimRunning = false;
}

  pauseSim() {
      this.isSimPaused = true;
  }

  sleep(ms: number) {
    return new Promise( resolve => setTimeout(resolve, ms) );
  }
}
