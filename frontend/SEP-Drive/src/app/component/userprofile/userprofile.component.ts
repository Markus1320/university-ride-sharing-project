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
        if(value.username.toLowerCase() == username.toLowerCase()) {
          this.ownProfile = true;
        }
        //
      });
    });
  }

  protected readonly UserRole = UserRole;

  // Markus Tohn: Geldkonto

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
      this.refresh();
      this.successMessage = "";
      this.errorMessage = "";
    }
    this.balanceMenu = !this.balanceMenu;
  }

  increaseBalance() {
    if (this.paymentData.amount) {
      const username = sessionStorage.getItem("username");
      const password = sessionStorage.getItem("password");
      const id = sessionStorage.getItem("id");
      this.userService.deposit(username, password, id, this.formatAmount(this.paymentData.amount)).subscribe({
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

  formatAmount(amount: number) {
    return Math.floor(amount*100)/100
  }
}
