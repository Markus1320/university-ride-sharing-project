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

  constructor(private router: Router, private userservice: UserServiceService) {}

  errorMessage = '';

  username='';
  password='';

  valid_username='admin';
  valid_password='1234';

  login() {
    this.userservice.login(this.username, this.password).subscribe({
      next: () => {this.router.navigate(['two-factor-authentication'])},

      error: ()  => {this.errorMessage = "Fehler beim Login"}
    });
  }

  registration() {
    this.router.navigate(['registration'])
  }

}
