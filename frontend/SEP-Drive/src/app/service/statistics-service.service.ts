import { Injectable } from '@angular/core';
import {Observable, of} from "rxjs";
import {Statistics} from "../model/Statistics";

@Injectable({
  providedIn: 'root'
})
export class StatisticsServiceService {

  constructor() { }

  public getDailyStatistics(month : number, year : number) : Observable<Statistics[]> {
    return of();
  }

  public getMonthlyStatistics(year : number) : Observable<Statistics[]> {
    return of();
  }
}
