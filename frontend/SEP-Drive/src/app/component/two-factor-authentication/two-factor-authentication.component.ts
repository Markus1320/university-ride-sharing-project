import { Component } from '@angular/core';
import { Router } from '@angular/router';

@Component({
  selector: 'app-two-factor-authentication',
  standalone: false,
  templateUrl: './two-factor-authentication.component.html',
  styleUrl: './two-factor-authentication.component.css'
})
export class TwoFactorAuthenticationComponent {

  constructor(private router: Router) {}

  authentication_code = ''

  valid_authentication_code = '1234'

  errorMessage = ''

  authenticate() {
    if (this.authentication_code == this.valid_authentication_code) {
      this.router.navigate(['ride-request-creation'])
    }
    else {
      this.errorMessage = 'Sicherheitscode ungültig'
    }
  }

  resend() {
    console.log('E-Mail erneut senden angefordert')
  }







}
