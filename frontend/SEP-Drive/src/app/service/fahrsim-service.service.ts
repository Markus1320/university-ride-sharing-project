import { Injectable } from '@angular/core';
import { HttpClient } from "@angular/common/http";
import { backendUrl } from "../../environments/environment"
import { getAuthenticationHeader } from "./HeaderHelper";

export interface recalculateResponse {
  price: number,
  distance: number,
  duration: number
}

@Injectable({
  providedIn: 'root'
})
export class FahrsimServiceService {

  constructor(private http: HttpClient) { }

  public getRemainingWaypointCoords() {
    const url = backendUrl + "/api/fahrsim/getRemainingWaypointCoords";

    const username = sessionStorage.getItem("username");
    const password = sessionStorage.getItem("password");

    const header = getAuthenticationHeader(username!, password!);

    return this.http.get<[number, number][]>(url, { headers: header })
  }

  public recalculateRoute(coords: [number, number][]) {

    const url = backendUrl + "/api/fahrsim/recalculateRoute";

    const username = sessionStorage.getItem("username");
    const password = sessionStorage.getItem("password");

    const header = getAuthenticationHeader(username!, password!);

    const body = {
      coordinates: coords
    };

    return this.http.post<recalculateResponse>(url, body, { headers: header });
  }
}
