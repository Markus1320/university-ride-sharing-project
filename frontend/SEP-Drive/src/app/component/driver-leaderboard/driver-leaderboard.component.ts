import {Component, OnInit} from '@angular/core';
import {User} from "../../model/User";
import {UserServiceService} from "../../service/user-service.service";
import {UserRole} from "../../model/UserRole";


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

  drivers : User[] = [];
  allDrivers : User[] = [];

  searchText: string = "";
  isAsc : boolean = false;
  currentSortOption : SortOption = SortOption.USERNAME;

  constructor(private userService : UserServiceService) {
  }

  ngOnInit() {
    this.getDrivers();
  }

  getDrivers() {

    const username = sessionStorage.getItem("username");
    const password = sessionStorage.getItem("password");

    if(!username || !password) return;

    this.userService.getUsers(username, password).subscribe({
      next: (users : User[]) => {
        this.drivers = users.filter((user : User) => {
          return user.role == UserRole.DRIVER;
        });
        this.allDrivers = this.drivers;
      }
    });
  }

  onSearchTextChanged() {
    this.drivers = this.allDrivers.filter((value) => {
      return value.username.toLowerCase().includes(this.searchText.toLowerCase());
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
            return this.compare(a.username, b.username);

          return this.compare(b.username, a.username);
        })
        break;
      }

      case SortOption.NAME: {
        this.drivers.sort((a, b) => {
          if(this.isAsc)
            return this.compare(a.firstName+a.lastName, b.firstName+b.lastName);

          return this.compare(b.firstName+b.lastName, a.firstName+a.lastName);
        })
        break;
      }
      case SortOption.TOTALDISTANCE: {
        this.drivers.sort((a, b) => {
          if(this.isAsc)
            return this.compare(a.totalDistance, b.totalDistance);

          return this.compare(b.totalDistance, a.totalDistance);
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
            return this.compare(1, 2);

          return this.compare(2, 1);
        })
        break;
      }
      case SortOption.TOTALDRIVES: {
        this.drivers.sort((a, b) => {
          if(this.isAsc)
            return this.compare(5, 6);

          return this.compare(6, 3);
        })
        break;
      }
      case SortOption.EARNEDMONEY: {
        this.drivers.sort((a, b) => {
          if(this.isAsc)
            return this.compare(10, 3);

          return this.compare(4, 7);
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
    return distance.toString().replace(".", ",") + "km";
  }
  getSortOptions() {
    return Object.values(SortOption);
  }
}
