import { Component } from '@angular/core';
import {Router} from "@angular/router";
import {UserServiceService} from "../../service/user-service.service";
import {User} from "../../model/User";
import {NotificationServiceService} from "../../service/notification-service.service";

@Component({
  selector: 'app-login',
  standalone: false,
  templateUrl: './login.component.html',
  styleUrl: './login.component.css'
})
export class LoginComponent {

  constructor(public router: Router, private userservice: UserServiceService, private notificationService : NotificationServiceService) {}

  errorMessage = '';
  successMessage = '';

  username='';
  password='';
  userid = '';
  userrole = '';

  loginsuccess = false;
  authentication_code = '';

  // Login

  login() {
    this.userservice.login(this.username, this.password).subscribe({
      next: (user: User) => {
        this.userid = user.id.toString();
        this.errorMessage = '';
        this.loginsuccess = true;
        this.userrole = user.role;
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

  // Zwei-Faktor-Authentifizierung

  authenticate() {
    this.userservice.authenticate(this.username, this.authentication_code).subscribe({
      next: () => {
        sessionStorage.setItem('username', this.username);
        sessionStorage.setItem('password', this.password);
        sessionStorage.setItem('id', this.userid);
        sessionStorage.setItem('role', this.userrole)
        this.router.navigate(['ride-request'])
        this.notificationService.onLogin();
      },
      error: () => {this.errorMessage = 'Überprüfungscode ungültig'; this.successMessage = ''}
    })
  }

  resend() {
    this.userservice.resend(this.username).subscribe({
      next: () => {this.successMessage = 'E-Mail erneut gesendet'; this.errorMessage = ''},
      error: () => {this.errorMessage = 'E-Mail erneut senden fehlgeschlagen'; this.successMessage = ''}
    })
  }
}
