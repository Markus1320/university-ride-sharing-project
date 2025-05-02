import { Injectable } from '@angular/core';
import {Observable} from "rxjs";
import {HttpClient} from "@angular/common/http";

@Injectable({
  providedIn: 'root'
})
export class RouteServiceService {

  constructor(private http : HttpClient) { }

  public getRoute() : Observable<any>
  {
    return this.http.get('assets/TestRoute.json');
  }
}
