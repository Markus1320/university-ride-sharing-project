import { Component } from '@angular/core';
import {Router} from "@angular/router";

@Component({
  selector: 'app-login',
  standalone: false,
  templateUrl: './login.component.html',
  styleUrl: './login.component.css'
})
export class LoginComponent {

  constructor(private router: Router) {}

  errorMessage = '';

  username='';
  password='';

  valid_username='admin';
  valid_password='1234';

  login() {
    if(this.username == this.valid_username && this.password == this.valid_password){
      this.router.navigate(['two-factor-authentication'])
    }
    else {
      this.errorMessage = 'Benutzername oder Passwort ist falsch'
    }
  }

  registration() {
    this.router.navigate(['registration'])
  }

}
