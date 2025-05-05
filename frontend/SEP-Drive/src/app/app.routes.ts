import { Routes } from '@angular/router';
import { LoginComponent } from './component/login/login.component';
import {RegistrationComponent} from "./component/registration/registration.component";
import {RideRequestCreationComponent} from "./component/ride-request-creation/ride-request-creation.component";

export const routes: Routes = [
  {path: '', component: LoginComponent },  // Startseite = LoginComponent
  {path: 'registration', component: RegistrationComponent},
  {path: 'ride-request-creation', component: RideRequestCreationComponent}
];
