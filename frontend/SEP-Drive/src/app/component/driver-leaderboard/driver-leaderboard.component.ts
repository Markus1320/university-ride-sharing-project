import {Component, OnInit} from '@angular/core';
import {User} from "../../model/User";
import {UserServiceService} from "../../service/user-service.service";
import {UserRole} from "../../model/UserRole";
import {DriverLeaderboardServiceService} from "../../service/driver-leaderboard-service.service";
import {LeaderboardEntry} from "../../model/LeaderaboardEntry";
import {getDurationString} from "../../model/DurationHelper";


enum SortOption {
  USERNAME = "Benutzername",
  NAME = "Name",
  TOTALDISTANCE = "Distanz",
  AVERAGERATING = "Bewertung",
  TOTALDURATION = "Fahrtdauer",
  TOTALDRIVES = "Fahrten",
  EARNEDMONEY = "Umsatz"
}
@Component({
  selector: 'app-driver-leaderboard',
  standalone: false,
  templateUrl: './driver-leaderboard.component.html',
  styleUrl: './driver-leaderboard.component.css'
})
export class DriverLeaderboardComponent implements OnInit {

  drivers : LeaderboardEntry[] = [];
  allDrivers : LeaderboardEntry[] = [];

  searchText: string = "";
  isAsc : boolean = false;
  currentSortOption : SortOption = SortOption.USERNAME;

  constructor(private userService : UserServiceService, private leaderboardService : DriverLeaderboardServiceService) {
  }

  ngOnInit() {
    this.getDrivers();
  }

  getDrivers() {

    const username = sessionStorage.getItem("username");
    const password = sessionStorage.getItem("password");

    if(!username || !password) return;

    this.leaderboardService.getLeaderboard(username, password).subscribe({
      next: (entry : LeaderboardEntry[]) => {
        this.drivers = entry;
        this.allDrivers = entry;
      }
    });
  }

  onSearchTextChanged() {
    this.drivers = this.allDrivers.filter((value) => {
      return (value.user.firstName+value.user.lastName).toLowerCase().includes(this.searchText.replace(" ", "").toLowerCase());
    });
  }

  sortRideRequests(sortOptionString : string) {
    const sortOption = sortOptionString as SortOption;

    if (this.currentSortOption == sortOption) {
      this.isAsc = !this.isAsc;
    } else {
      this.isAsc = true;
      this.currentSortOption = sortOption;
    }

    switch (sortOption) {
      case SortOption.USERNAME: {
        this.drivers.sort((a, b) => {
          if(this.isAsc)
            return this.compare(a.user.username, b.user.username);

          return this.compare(b.user.username, a.user.username);
        })
        break;
      }

      case SortOption.NAME: {
        this.drivers.sort((a, b) => {
          if(this.isAsc)
            return this.compare(a.user.firstName+a.user.lastName, b.user.firstName+b.user.lastName);

          return this.compare(b.user.firstName+b.user.lastName, a.user.firstName+a.user.lastName);
        })
        break;
      }
      case SortOption.TOTALDISTANCE: {
        this.drivers.sort((a, b) => {
          if(this.isAsc)
            return this.compare(a.distance, b.distance);

          return this.compare(b.distance, a.distance);
        })
        break;
      }
      case SortOption.AVERAGERATING: {
        this.drivers.sort((a, b) => {
          if(this.isAsc)
            return this.compare(a.rating, b.rating);

          return this.compare(b.rating, a.rating);
        })
        break;
      }
      case SortOption.TOTALDURATION: {
        this.drivers.sort((a, b) => {
          if(this.isAsc)
            return this.compare(a.duration, b.duration);

          return this.compare(b.duration, a.duration);
        })
        break;
      }
      case SortOption.TOTALDRIVES: {
        this.drivers.sort((a, b) => {
          if(this.isAsc)
            return this.compare(a.rides, b.rides);

          return this.compare(b.rides, a.rides);
        })
        break;
      }
      case SortOption.EARNEDMONEY: {
        this.drivers.sort((a, b) => {
          if(this.isAsc)
            return this.compare(a.earnings, b.earnings);

          return this.compare(b.earnings, a.earnings);
        })
        break;
      }
    }
  }

  compare(a : any, b : any) : number {
    return a > b ? 1 : a < b ? -1 : 0;
  }

  getSortSymbol(searchOption : string): string {
    if(this.currentSortOption == searchOption) {
      return this.isAsc ? "↑" : "↓";
    }
    return "↑";
  }

  getDistanceString(distance : number) {
    return this.round(distance/1000, 3).toString().replace(".", ",") + "km";
  }

  getDurationString(duration : number) {
    return getDurationString(duration);
  }

  round(x : number, length : number) {
    const factor = Math.pow(10, length);
    x *= factor;
    x = Math.floor(x);
    return x/factor;
  }
  getSortOptions() {
    return Object.values(SortOption);
  }
}
