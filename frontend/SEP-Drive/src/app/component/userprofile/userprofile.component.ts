import { Component, OnInit} from '@angular/core';
import {ActivatedRoute, Router} from "@angular/router";
import {User} from "../../model/User";
import {UserServiceService} from "../../service/user-service.service";
import {UserRole} from "../../model/UserRole";

@Component({
  selector: 'app-userprofile',
  standalone: false,
  templateUrl: './userprofile.component.html',
  styleUrl: './userprofile.component.css'
})
export class UserprofileComponent implements OnInit {

  user : User = new User();
  // Markus
  ownProfile = false;
  //
  constructor(private route: ActivatedRoute, private userService : UserServiceService) {
  }

  ngOnInit() {
  const username = sessionStorage.getItem("username");
  const password = sessionStorage.getItem("password");
  const id = sessionStorage.getItem("id");

  if(!username || !password) return;

    this.route.params.subscribe(params => {
      const id : number = params['id'];
      this.userService.getUser(username, password, id).subscribe((value: User) => {
        this.user = value;
        // Markus
        if(value.username == username) {
          this.ownProfile = true;
        }
        //
      });
    });
  }

  protected readonly UserRole = UserRole;

  // Markus Tohn
  // Geldkonto
  balance = 97.49;
  balanceMenu = false;
  paymentData = {
    firstname: '',
    lastname:'',
    iban: '',
    amount: null,
  };
  successMessage = "";
  errorMessage = "";

  toggleBalanceMenu() {
    if(this.balanceMenu) {
      this.refresh()
    }
    this.balanceMenu = !this.balanceMenu;
  }

  increaseBalance() {
    if (this.paymentData.amount && this.balance + this.paymentData.amount < 500) {
      const username = sessionStorage.getItem("username");
      const password = sessionStorage.getItem("password");
      const id = sessionStorage.getItem("id");
      this.userService.deposit(username, password, id, this.paymentData.amount).subscribe({
        next: () => {
          this.successMessage = "Zahlung erfolgreich!";
          this.errorMessage = ""
        },
        error: () => {
          this.successMessage = "";
          this.errorMessage = "Zahlung nicht erfolgt!"
        }
      })
    }
    else {
      this.successMessage = "";
      this.errorMessage = "Maximaler Kontostand erreicht!"
    }
  }

  refresh() {
    const username = sessionStorage.getItem("username");
    const password = sessionStorage.getItem("password");
    const id = sessionStorage.getItem("id");

    if(!username || !password) return;

    this.route.params.subscribe(params => {
      const id : number = params['id'];
      this.userService.getUser(username, password, id).subscribe((value: User) => {
        this.user = value;
      });
    });
  }

  // Fahrthistorie
  history = [
    {id: 1, date: new Date("2001-11-21"), time: "17:30", distance: 27, duration: 30, price: 7.99, ratingC: 4, ratingD: 5, customer: "Kim Possible", usernameC: "KP", driver: "Ron Stoppable", usernameD: "RufusNaco"},
    {id: 2, date: new Date("2002-11-21"), time: "12:15", distance: 7, duration: 20, price: 5.49, ratingC: 5, ratingD: 4, customer: "Ron Stoppable", usernameC: "RufusNaco", driver: "Dagobert Duck", usernameD: "RichDuck"},
    {id: 3, date: new Date("2002-01-11"), time: "09:45", distance: 2, duration: 10, price: 3.99, ratingC: 3, ratingD: 3, customer: "Spongebob", usernameC: "Spongy", driver: "American Dragon", usernameD: "JakeLong"},
    {id: 4, date: new Date("2003-09-11"), time: "13:00", distance: 271, duration: 240, price: 35.00, ratingC: 2, ratingD: 5, customer: "Bart Simpson", usernameC: "El Barto", driver: "Kim Possible", usernameD: "KP"},
    {id: 5, date: new Date("2004-11-11"), time: "08:20", distance: 12, duration: 25, price: 6.50, ratingC: 4, ratingD: 4, customer: "Dagobert Duck", usernameC: "RichDuck", driver: "Bart Simpson", usernameD: "El Barto"},
    {id: 6, date: new Date("2005-11-16"), time: "22:00", distance: 57, duration: 50, price: 11.99, ratingC: 5, ratingD: 2, customer: "American Dragon", usernameC: "JakeLong", driver: "Spongebob", usernameD: "Spongy"},
    {id: 7, date: new Date("2006-11-11"), time: "14:30", distance: 27, duration: 35, price: 8.99, ratingC: 3, ratingD: 3, customer: "Timmy Turner", usernameC: "Timmy", driver: "Dagobert Duck", usernameD: "RichDuck"},
    {id: 8, date: new Date("2007-11-14"), time: "19:10", distance: 97, duration: 70, price: 17.50, ratingC: 4, ratingD: 5, customer: "Spongebob", usernameC: "Spongy", driver: "Shaggy Rogers", usernameD: "Zoinks"},
    {id: 9, date: new Date("2008-11-11"), time: "07:00", distance: 27, duration: 30, price: 7.99, ratingC: 4, ratingD: 5, customer: "Danny Phantom", usernameC: "GhostBoy", driver: "Bart Simpson", usernameD: "El Barto"},
    {id: 10, date: new Date("2008-11-13"), time: "11:15", distance: 207, duration: 180, price: 29.99, ratingC: 4, ratingD: 4, customer: "Jimmy Neutron", usernameC: "BoyGenius", driver: "American Dragon", usernameD: "JakeLong"},
    {id: 11, date: new Date("2008-11-11"), time: "13:30", distance: 27, duration: 50, price: 9.49, ratingC: 1, ratingD: 2, customer: "Bart Simpson", usernameC: "El Barto", driver: "Ron Stoppable", usernameD: "RufusNaco"},
    {id: 12, date: new Date("2008-11-13"), time: "20:30", distance: 277, duration: 300, price: 39.99, ratingC: 3, ratingD: 4, customer: "Spongebob", usernameC: "Spongy", driver: "Danny Phantom", usernameD: "GhostBoy"},
    {id: 13, date: new Date("2009-11-15"), time: "17:15", distance: 27, duration: 30, price: 7.99, ratingC: 4, ratingD: 3, customer: "Ron Stoppable", usernameC: "RufusNaco", driver: "Jimmy Neutron", usernameD: "BoyGenius"},
    {id: 14, date: new Date("2009-11-17"), time: "17:30", distance: 87, duration: 60, price: 13.99, ratingC: 5, ratingD: 5, customer: "Dagobert Duck", usernameC: "RichDuck", driver: "American Dragon", usernameD: "JakeLong"},
    {id: 15, date: new Date("2011-11-19"), time: "19:30", distance: 29, duration: 50, price: 9.99, ratingC: 4, ratingD: 5, customer: "Bart Simpson", usernameC: "El Barto", driver: "Spongebob", usernameD: "Spongy"},
    {id: 16, date: new Date("2020-11-10"), time: "17:30", distance: 27, duration: 30, price: 7.99, ratingC: 4, ratingD: 1, customer: "Timmy Turner", usernameC: "Timmy", driver: "Shaggy Rogers", usernameD: "Zoinks"},
    {id: 17, date: new Date("2021-03-05"), time: "06:00", distance: 3, duration: 10, price: 2.99, ratingC: 5, ratingD: 5, customer: "Spongebob", usernameC: "Spongy", driver: "Ron Stoppable", usernameD: "RufusNaco"},
    {id: 18, date: new Date("2022-04-22"), time: "15:40", distance: 59, duration: 45, price: 10.49, ratingC: 2, ratingD: 4, customer: "Kim Possible", usernameC: "KP", driver: "Dagobert Duck", usernameD: "RichDuck"},
    {id: 19, date: new Date("2023-12-01"), time: "10:10", distance: 120, duration: 90, price: 21.99, ratingC: 4, ratingD: 3, customer: "Danny Phantom", usernameC: "GhostBoy", driver: "American Dragon", usernameD: "JakeLong"},
    {id: 20, date: new Date("2024-05-25"), time: "18:45", distance: 42, duration: 35, price: 8.49, ratingC: 3, ratingD: 2, customer: "Jimmy Neutron", usernameC: "BoyGenius", driver: "Shaggy Rogers", usernameD: "Zoinks"},
  ];
  field = "id";
  direction = true;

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

    // Sortieren
    this.history.sort((a, b) => {
      const aVal = (a as any)[field];
      const bVal = (b as any)[field];
      // strings vergleichen
      if(typeof aVal == "string"){
        if(this.direction){
          return aVal.localeCompare(bVal)
        }
        else {
          return bVal.localeCompare(aVal)
        }
      }
      // numbers vergleichen
      else{
        if(this.direction){
          return aVal - bVal;
        }
        else {
          return bVal - aVal;
        }
      }
    })
  }

}
