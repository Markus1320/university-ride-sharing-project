import { Component, OnInit } from '@angular/core';
import {User} from "../../model/User";
import {ActivatedRoute} from "@angular/router";
import {UserServiceService} from "../../service/user-service.service";

@Component({
  selector: 'app-ride-history',
  standalone: false,
  templateUrl: './ride-history.component.html',
  styleUrl: './ride-history.component.css'
})
export class RideHistoryComponent implements OnInit{

  rideHistory: any[] = [];
  rideHistoryFiltered: any[] = [];
  searchText = "";
  placeholder = "Fahrername suchen..."
  driver = false;
  field = "id";
  direction = true;

  constructor(private userService : UserServiceService) {
  }

  ngOnInit() {
    const username = sessionStorage.getItem("username");
    const password = sessionStorage.getItem("password");
    const userRole = sessionStorage.getItem('role');
    if(userRole == "DRIVER") {
      this.driver = true
      this.placeholder = "Kundenname suchen..."
    }

    if(!username || !password) return;

    this.userService.getHistory(username, password).subscribe((value: any) =>{
      console.log(value)

      this.rideHistory = value;
      this.rideHistoryFiltered = value;
    })
  }

  onSearchTextChanged() {
    if(this.driver) {
      this.rideHistoryFiltered = this.rideHistory.filter((value) => {
        return value.benutzernameKunde.toLowerCase().includes(this.searchText.toLowerCase())
      });
    }
    else {
      this.rideHistoryFiltered = this.rideHistory.filter((value) => {
        return value.benutzerNameFahrer.toLowerCase().includes(this.searchText.toLowerCase())
      });
    }
  }

  sortBy(field: string) {
    // Feld- und Richtungswechsel
    if(this.field == field){
      this.direction = !this.direction;
    }
    else{
      this.field = field;
      this.direction = true;
    }
    console.log("Sortiere: " + this.field)
    console.log("Richtung: " + (this.direction ? "aufsteigend" : "absteigend"));

    // Sortieren
    this.rideHistoryFiltered.sort((a, b) => {
      let aVal: any;
      let bVal: any;
      // DateTimeString parsen
      if (field == "endtime") {
        aVal = new Date((a as any)[field].substring(0, 23));
        bVal = new Date((b as any)[field].substring(0, 23));
      } else {
        aVal = (a as any)[field];
        bVal = (b as any)[field];
      }

      // strings vergleichen
      if(typeof aVal == "string"){
        console.log("Vergleiche: strings")
        if(this.direction){
          return aVal.localeCompare(bVal)
        }
        else {
          return bVal.localeCompare(aVal)
        }
      }

      // numbers vergleichen
      else{
        console.log("Vergleiche: numbers")
        if(this.direction){
          return aVal - bVal;
        }
        else {
          return bVal - aVal;
        }
      }
    })
    console.log(this.rideHistory)
  }

  formateDateTime(dateTimeString: string){
    const date = new Date(dateTimeString).toLocaleDateString()
    const time = dateTimeString.substring(11, 16)
    return date + " " + time
  }

  formatDuration(duration: number){
    if(duration < 60) {
      return duration + "s"
    }
    const hours = Math.floor(duration / 3600);
    const minutes = Math.floor((duration % 3600)/60);
    const hour_format = hours > 0 ? hours + "h" : "";
    const minute_format = minutes > 0 ? " " + minutes + "min" : "";
    return hour_format + minute_format
  }

  formatDistance(distance: number){
    return (Math.floor(distance*1000)/1000).toFixed(2)
  }

}
