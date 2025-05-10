import { Component } from '@angular/core';
import {Router} from "@angular/router";
import {UserServiceService} from "../../service/user-service.service";

@Component({
  selector: 'app-login',
  standalone: false,
  templateUrl: './login.component.html',
  styleUrl: './login.component.css'
})
export class LoginComponent {

  constructor(public router: Router, private userservice: UserServiceService) {}

  errorMessage = '';

  email_address='';
  password='';

  login() {
    this.userservice.login(this.email_address, this.password).subscribe({
      next: () => {sessionStorage.setItem('user_email', this.email_address); this.router.navigate(['two-factor-authentication'])},

      error: ()  => {this.errorMessage = "Fehler beim Login"}
    });
  }

  registration() {
    this.router.navigate(['registration'])
  }

}
