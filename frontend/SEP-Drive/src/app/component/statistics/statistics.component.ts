import {Component, OnInit} from '@angular/core';
import {StatisticsServiceService} from "../../service/statistics-service.service";
import {Statistics} from "../../model/Statistics";

enum RangeOption {
  DAILY = "Tag",
  MONTHLY = "Monat"
}
enum StatisticOption {
  MONEY = "Einnahmen (€)",
  DISTANCE = "Distanz (km)",
  DURATION ="Fahrzeit (h)",
  RATING = "Bewertung (★)"
}

@Component({
  selector: 'app-statistics',
  standalone: false,
  templateUrl: './statistics.component.html',
  styleUrl: './statistics.component.css'
})
export class StatisticsComponent implements OnInit {

  data : any = [];
  colorScheme = 'vivid';
  rangeOption : RangeOption = RangeOption.MONTHLY;
  statisticOption : StatisticOption = StatisticOption.MONEY;
  selectedMonth : string = "Januar";
  selectedYear : number = 2025;
  availableYears : number[] = [];
  yearCount : number = 25;
  availableMonths : Map<string, number> = new Map<string, number>();

  constructor(private statisticService : StatisticsServiceService) {
  }

  ngOnInit(): void {

    for (let i: number = 2025; i > 2025-this.yearCount; i--) {
      this.availableYears.push(i);
    }

    this.availableMonths.set("Januar", 1);
    this.availableMonths.set("Februar", 2);
    this.availableMonths.set("März", 3);
    this.availableMonths.set("April", 4);
    this.availableMonths.set("Mai", 5);
    this.availableMonths.set("Juni", 6);
    this.availableMonths.set("Juli", 7);
    this.availableMonths.set("August", 8);
    this.availableMonths.set("September", 9);
    this.availableMonths.set("Oktober", 10);
    this.availableMonths.set("November", 11);
    this.availableMonths.set("Dezember", 12);

    this.updateData();
  }

  updateData() {
    switch (this.rangeOption) {

      case RangeOption.DAILY: {
        const month = this.availableMonths.get(this.selectedMonth);
        if(month == undefined) return;

        this.statisticService.getDailyStatistics(month, this.selectedYear).subscribe({
          next: (value : Statistics[]) => {
            this.applyData(value);
          }
        })
        break;
      }
      case RangeOption.MONTHLY: {
        this.statisticService.getMonthlyStatistics(this.selectedYear).subscribe({
          next: (value : Statistics[]) => {
            this.applyData(value);
          }
        })
        break;
      }
    }
  }

  applyData(currentData : Statistics[]) {
    let i = 1;
    this.data = [];
    for(let statistic of currentData) {
      this.data.push({
        "name": i,
        "value": this.getStatisticValue(statistic)
      });
      i++;
    }
  }

  getStatisticValue(statistic : Statistics) {
    switch (this.statisticOption) {
      case StatisticOption.MONEY: return statistic.earnings;
      case StatisticOption.DISTANCE: return this.round(statistic.distance / 1000);
      case StatisticOption.DURATION: return this.round(statistic.duration/60/60);
      case StatisticOption.RATING: return statistic.rating;
    }
  }

  round(x : number) {
    x *= 1000;
    x = Math.round(x);
    return x/1000;
  }

  onRangeOptionChanged() {
    this.updateData();
  }

  onStatisticOptionChanged() {
    this.updateData();
  }

  onMonthOptionChanged() {
    this.updateData();
  }

  onYearOptionChanged() {
    this.updateData();
  }

  getRangeOptions() {
    return Object.values(RangeOption);
  }

  getStatisticOptions() {
    return Object.values(StatisticOption);
  }
  protected readonly RangeOption = RangeOption;
}
