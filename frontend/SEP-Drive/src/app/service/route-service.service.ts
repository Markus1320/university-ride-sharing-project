import { Injectable } from '@angular/core';
import {map, Observable, of} from "rxjs";
import {HttpClient, HttpHeaders, HttpParams} from "@angular/common/http";
import {Address} from "../model/Address";
import {Route} from "../model/Route";
import {PointOfInterest} from "../model/PointOfInterest";
import {getDistance} from "geolib";

@Injectable({
  providedIn: 'root'
})
export class RouteServiceService {

  private readonly apiKey = "5b3ce3597851110001cf624855cb912352414f98b6b40f68a39b374d";

  constructor(private http : HttpClient) { }

  public getTestRoute() : Observable<any>
  {
    return this.http.get('assets/TestRoute.json');
  }

  public getRoute(start : [number, number], end : [number, number]): Observable<Route>
  {
    const url = "https://api.openrouteservice.org/v2/directions/driving-car/geojson";

    const header = new HttpHeaders({
      'Authorization': this.apiKey,
      'Content-Type': 'application/json'
    });

    const body = {
      coordinates: [
        start,
        end
      ]
    };

    return this.http.post(url, body, { headers: header, responseType: 'json'})
      .pipe(map((route : any) => {
        route.features.push({
          type: 'Feature',
          geometry: {
            type: 'Point',
            coordinates: start,
          }
        });
        route.features.push({
          type: 'Feature',
          geometry: {
            type: 'Point',
            coordinates: end,
          }
        });

        return new Route(route);
      }));
  }

  public getAddressCoordinates(address : Address): Observable<[number, number]>
  {
    const url = "https://api.openrouteservice.org/geocode/search";

    let params = new HttpParams().set('api_key', this.apiKey).set('text', address.toString());

    return this.http.get(url, { params }).pipe(map((json : any) => {
      if(json.features.length == 0) {
        throw new Error("Adresse ist nicht gültig!");
      }
      return json.features[0].geometry.coordinates;
    }));
  }

  public getPOIs() : Observable<PointOfInterest[]>
  {
    const url = "https://api.openrouteservice.org/pois";

    const header = new HttpHeaders({
      'Authorization': this.apiKey,
      'Content-Type': 'application/json'
    });

    const body = {
      request: 'pois',
      geometry:{
        geojson: {
          type: 'Point',
          coordinates: [7.011384, 51.462302]
        },
        buffer: 150
      }
    };


    return this.http.post(url, body, { headers: header, responseType: 'text' })
      .pipe(map((text) => {
        text = text.replaceAll('NaN', '0');
        let value = JSON.parse(text);

        if(value.features.length == 0) throw new Error("Kein POI wurde gefunden");

        let pois : PointOfInterest[] = [];
        for(let feature of value.features)
        {
          if(!feature.properties.osm_tags) continue;

          let poi = new PointOfInterest();
          poi.coordinates = feature.geometry.coordinates;
          poi.name = feature.properties.osm_tags.name;

          pois.push(poi);
        }

        return pois;
      }));
  }

  getDefaultPOIs() : PointOfInterest[] {
    return [
      Object.assign(new PointOfInterest(), {
        name: "Essen Hbf",
        coordinates: [7.013889, 51.451389]
      }),
      Object.assign(new PointOfInterest(), {
        name: "R14 Audimax",
        coordinates: [7.016390, 51.460931]
      })
    ];
  }

  getDistance(a : [number, number], b : [number, number]) : number {
    const distance = getDistance({lon: a[0], lat: a[1]}, {lon: b[0], lat: b[1]});
    return distance / 1000;
  }
}
