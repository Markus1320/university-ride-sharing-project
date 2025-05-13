import { Component } from '@angular/core';
import {Router} from "@angular/router";
import {UserServiceService} from "../../service/user-service.service";
import {User} from "../../model/User";

@Component({
  selector: 'app-login',
  standalone: false,
  templateUrl: './login.component.html',
  styleUrl: './login.component.css'
})
export class LoginComponent {

  constructor(public router: Router, private userservice: UserServiceService) {}

  errorMessage = '';

  username='';
  password='';

  login() {
    this.userservice.login(this.username, this.password).subscribe({
      next: (user: User) => {
        sessionStorage.setItem('username', this.username);
        sessionStorage.setItem('password', this.password);
        sessionStorage.setItem('id', user.id.toString())
        this.router.navigate(['two-factor-authentication'])
      },

      error: (err) => {
        console.error("Fehler beim Login:", err);
        this.errorMessage = "Fehler beim Login";
      }
    });
  }

  registration() {
    this.router.navigate(['registration'])
  }

}
