import { Component } from '@angular/core';
import { Router } from '@angular/router';
import { UserServiceService} from "../../service/user-service.service";

@Component({
  selector: 'app-two-factor-authentication',
  standalone: false,
  templateUrl: './two-factor-authentication.component.html',
  styleUrl: './two-factor-authentication.component.css'
})
export class TwoFactorAuthenticationComponent {

  constructor(private router: Router, private userservice: UserServiceService) {}

  username = sessionStorage.getItem('username') || ''
  authentication_code = '';
  errorMessage = '';
  successMessage = '';

  authenticate() {
    this.userservice.authenticate(this.username, this.authentication_code).subscribe({
      next: () => {this.router.navigate(['ride-request-creation'])},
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
