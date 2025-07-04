import {Component, OnInit} from '@angular/core';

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
  rangeOption : RangeOption = RangeOption.DAILY;
  statisticOption : StatisticOption = StatisticOption.MONEY;
  availableYears : number[] = [];
  yearCount : number = 25;
  availableMonths : Map<string, number> = new Map<string, number>();

  monthlyData = [
    {
      "name": "Januar",
      "value": 1200
    },
    {
      "name": "Februar",
      "value": 950
    },
    {
      "name": "März",
      "value": 1120
    },
    {
      "name": "April",
      "value": 1340
    },
    {
      "name": "Mai",
      "value": 880
    },
    {
      "name": "Juni",
      "value": 1200
    },
    {
      "name": "Juli",
      "value": 950
    },
    {
      "name": "August",
      "value": 1120
    },
    {
      "name": "September",
      "value": 1340
    },
    {
      "name": "Oktober",
      "value": 880
    },
    {
      "name": "November",
      "value": 1340
    },
    {
      "name": "Dezember",
      "value": 880
    },
  ];

  dailyData = [
    {
      "name": "01",
      "value": 1200
    },
    {
      "name": "02",
      "value": 950
    }
  ];

  ngOnInit(): void {
    this.data = this.dailyData;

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
  }

  onRangeOptionChanged() {
    this.data = this.rangeOption == RangeOption.DAILY ? this.dailyData : this.monthlyData;
  }

  onStatisticOptionChanged() {
  }

  getRangeOptions() {
    return Object.values(RangeOption);
  }

  getStatisticOptions() {
    return Object.values(StatisticOption);
  }
  protected readonly RangeOption = RangeOption;
}
