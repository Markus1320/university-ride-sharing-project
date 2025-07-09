import { Injectable } from '@angular/core';
import {HttpClient} from "@angular/common/http";
import {map, Observable} from "rxjs";
import {LeaderboardEntry} from "../model/LeaderaboardEntry";
import {backendUrl} from "../../environments/environment";
import {getAuthenticationHeader} from "./HeaderHelper";
import {parseUser} from "./UserHelper";

@Injectable({
  providedIn: 'root'
})
export class DriverLeaderboardServiceService {
  constructor(private http : HttpClient) { }

  getLeaderboard(username : string, password : string) : Observable<LeaderboardEntry[]> {
    return this.http.get(backendUrl + "/api/leaderboard/get", {headers: getAuthenticationHeader(username, password)}).pipe(map(json => {
      let entries : LeaderboardEntry[] = [];
      for(let jsonEntry of json as any[]) {
        entries.push(this.parseEntry(jsonEntry));
      }
      return entries;
    }));
  }

  parseEntry(json : any) : LeaderboardEntry {
    let entry = new LeaderboardEntry();
    entry.user = parseUser(json.user);
    entry.earnings = json.totalEarnings;
    entry.distance = json.totalDistance;
    entry.rating = json.averageRating;
    entry.rides = json.totalRides;
    entry.duration = json.totalDriveTime;

    return entry;
  }
}
