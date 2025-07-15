import { Injectable } from '@angular/core';
import {map, Observable, of} from "rxjs";
import {Statistics} from "../model/Statistics";
import {HttpClient} from "@angular/common/http";
import {backendUrl} from "../../environments/environment";
import {getAuthenticationHeader} from "./HeaderHelper";

@Injectable({
  providedIn: 'root'
})
export class StatisticsServiceService {

  constructor(private http : HttpClient) { }

  public getDailyStatistics(month : number, year : number) : Observable<Statistics[]> {
    const header = getAuthenticationHeader(sessionStorage.getItem("username") as string, sessionStorage.getItem("password") as string);

    return this.http.get(backendUrl + "/api/statistics/daily?month=" + month + "&year=" + year, {headers: header}).pipe(map((json) => {
      const array = json as any[];
      let statistics : Statistics[] = [];
      for(let i = 1; i <= this.getMonthDayCount(month, year); i++) {
        const statisticJson = array.find((element) => {
          return element.day == i;
        });

        if(statisticJson == undefined) statistics.push(new Statistics());
        else statistics.push(this.parseStatistic(statisticJson));
      }

      return statistics;
    }));
  }

  public getMonthlyStatistics(year : number) : Observable<Statistics[]> {
    const header = getAuthenticationHeader(sessionStorage.getItem("username") as string, sessionStorage.getItem("password") as string);

    return this.http.get(backendUrl + "/api/statistics/monthly?year=" + year, {headers: header}).pipe(map((json) => {
      const array = json as any[];
      let statistics : Statistics[] = [];
      for(let i = 1; i <= 12; i++) {
        const statisticJson = array.find((element) => {
          return element.month == i;
        });
        if(statisticJson == undefined) statistics.push(new Statistics());
        else statistics.push(this.parseStatistic(statisticJson));
      }

      return statistics;
    }));
  }

  getMonthDayCount(month : number, year : number) : number {
    return new Date(year, month, 0).getDate();
  }

  parseStatistic(statisticJSON : any): Statistics {
    let statistic : Statistics = new Statistics();

    statistic.earnings = statisticJSON.totalEarnings;
    statistic.distance = statisticJSON.totalDistance;
    statistic.duration = statisticJSON.totalDuration;
    statistic.rating = statisticJSON.avgRating;

    return statistic;
  }
}
