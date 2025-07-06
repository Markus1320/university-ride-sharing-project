import { AfterViewInit, Component, EventEmitter, Input, Output } from '@angular/core';
import * as leaflet from 'leaflet';
import { Feature, LineString, Point, Position } from 'geojson';

@Component({
  selector: 'app-map',
  standalone: false,
  templateUrl: './map.component.html',
  styleUrl: './map.component.css'
})
export class MapComponent implements AfterViewInit {
  private markerIcon!: leaflet.Icon;
  protected map!: leaflet.Map;
  protected isRouteShown: boolean = false;
  protected routeCoords!: Position[];

  private routeLayer!: leaflet.GeoJSON;

  private greenMarkerIcon = leaflet.icon({
    iconUrl: 'assets/marker-icon-2x-green.png',
    iconSize: [25, 41],
    iconAnchor: [12, 41],
    popupAnchor: [1, -34],
    shadowUrl: 'assets/marker-shadow.png',
    shadowSize: [41, 41],
  });

  private redMarkerIcon = leaflet.icon({
    iconUrl: 'assets/marker-icon-2x-red.png',
    iconSize: [25, 41],
    iconAnchor: [12, 41],
    popupAnchor: [1, -34],
    shadowUrl: 'assets/marker-shadow.png',
    shadowSize: [41, 41],
  });

  @Input("route") public set routeJson(value: any) {
    this.routeLayer?.removeFrom(this.map);

    if (value == null) return;

    this.showRoute(value);
  }

  @Input("showFahrSim") public showFahrSim: boolean = false;
  @Output() routeChanged = new EventEmitter();
  ngAfterViewInit() {
    this.markerIcon = leaflet.icon({
      iconUrl: 'assets/marker-icon-2x-yellow.png',
      iconSize: [25, 41],
      iconAnchor: [12, 41],
      popupAnchor: [1, -34],
      // iconRetinaUrl: 'assets/marker-icon-2x.png',
      shadowUrl: 'assets/marker-shadow.png',
      shadowSize: [41, 41],
    });

    this.createMap();
  }

  createMap() {
    this.map = leaflet.map('map');
    this.map.setView([51.505, -0.09], 13);

    leaflet.tileLayer('https://{s}.tile.openstreetmap.org/{z}/{x}/{y}.png', {
      attribution: '© OpenStreetMap contributors'
    }).addTo(this.map);
  }

  showRoute(routeJson: any) {
    if (routeJson == null) {
      this.routeLayer.removeLayer(this.routeLayer);
      this.isRouteShown = false;
      return;
    }

    let waypoints: { name: string, coordinates: [number, number] }[] = [];
    this.routeLayer = leaflet.geoJson(routeJson, {
      onEachFeature: (feature: Feature, layer: any) => {
        if (feature.geometry.type === 'LineString') {
          this.routeCoords = (feature.geometry as LineString).coordinates;
          return;
        }
        if (feature.geometry.type != 'Point') return;

        let name = feature.properties != null && feature.properties['label'] != undefined ?
          feature.properties['label'] as string : '';
        let coords = (feature.geometry as Point).coordinates;
        waypoints.push({ name: name, coordinates: [coords[1], coords[0]] });
      },
      style: {
        color: 'blue'
      }
    });

    this.routeLayer.addTo(this.map);


    this.routeLayer.eachLayer((layer) => {
      if (layer instanceof leaflet.Marker) {
        layer.removeFrom(this.map);
      }
    });

    let start = waypoints[0];
    let end = waypoints[waypoints.length - 1]

    this.map.setView(start.coordinates, 13);

    let marker = leaflet.marker(start.coordinates, { icon: this.greenMarkerIcon });
    if (start.name != '') marker.bindPopup(start.name);
    marker.addTo(this.routeLayer);

    marker = leaflet.marker(end.coordinates, { icon: this.redMarkerIcon });
    if (end.name != '') marker.bindPopup(end.name);
    marker.addTo(this.routeLayer);

    for (let i = 1; i < waypoints.length - 1; i++) {
      let waypoint = waypoints[i];
      let marker = leaflet.marker(waypoint.coordinates, { icon: this.markerIcon });
      if (waypoint.name != '') marker.bindPopup(waypoint.name);

      marker.addTo(this.routeLayer);
    }

    this.isRouteShown = true;
  }
}
