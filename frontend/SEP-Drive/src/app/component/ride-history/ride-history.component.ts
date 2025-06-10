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
  driver = false;
  field = "id";
  direction = true;

  constructor(private userService : UserServiceService) {
  }

  ngOnInit() {
    const username = sessionStorage.getItem("username");
    const password = sessionStorage.getItem("password");
    const userRole = sessionStorage.getItem('role')
    if(userRole == "DRIVER") {
      this.driver = true
    }

    if(!username || !password) return;

    this.userService.getHistory(username, password).subscribe((value: any) =>{
      console.log(value)

      this.rideHistory = value
    })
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
    console.log("sorting by: " + this.field)
    console.log(this.rideHistory)

    // Sortieren
    this.rideHistory.sort((a, b) => {
      const aVal = (a as any)[field];
      const bVal = (b as any)[field];

      // strings vergleichen
      if(typeof aVal == "string"){
        console.log("Vergleiche strings")
        if(this.direction){
          return aVal.localeCompare(bVal)
        }
        else {
          return bVal.localeCompare(aVal)
        }
      }

      // numbers vergleichen
      else{
        console.log("Vergleiche numbers")
        if(this.direction){
          return aVal - bVal;
        }
        else {
          return bVal - aVal;
        }
      }
    })
  }

  formateDateTime(dateTimeString: string){
    const date = new Date(dateTimeString.split('T')[0]).toLocaleDateString()
    const time = dateTimeString.split(/:(?=.*:)/)[1].split('.')[0]
    return date + " " + time
  }
}
