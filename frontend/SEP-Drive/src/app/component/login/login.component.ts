import { Component } from '@angular/core';
import {FormsModule} from "@angular/forms";
import {Router} from "@angular/router";

@Component({
  selector: 'app-login',
  standalone: true,
  imports: [FormsModule],
  templateUrl: './login.component.html',
  styleUrl: './login.component.css'
})
export class LoginComponent {

  constructor(private router: Router) {}

  errorMessage: string = '';

  username='';
  password='';

  valid_username='admin';
  valid_password='1234';

  login() {
    if(this.username == this.valid_username && this.password == this.valid_password){
      this.router.navigate(['ride-request-creation'])
    }
    else {
      this.errorMessage = 'Benutzername oder Passwort ist falsch'
      alert("Benutzername oder Passwort ist falsch")
    }
  }

  registration() {
    this.router.navigate(['registration'])
  }

}
