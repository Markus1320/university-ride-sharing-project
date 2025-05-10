import { Component } from '@angular/core';
import { Router } from '@angular/router';

@Component({
  selector: 'app-root',
  standalone: false,
  templateUrl: './app.component.html',
  styleUrl: './app.component.css'
})
export class AppComponent {
  title = 'SEP-Drive';

  constructor (private router: Router) {}

  excludedRoutes = ['/', '/two-factor-authentication', '/registration'];

  shouldShowNavbar(): boolean {
    return !this.excludedRoutes.includes(this.router.url);
  }

}
