import {RouterModule, Routes} from "@angular/router";
import {LoginComponent} from "./component/login/login.component";
import {TwoFactorAuthenticationComponent} from "./component/two-factor-authentication/two-factor-authentication.component";
import {RegistrationComponent} from "./component/registration/registration.component";
import {RideRequestCreationComponent} from "./component/ride-request-creation/ride-request-creation.component";
import {UserprofilesComponent} from "./component/userprofiles/userprofiles.component";
import {NgModule} from "@angular/core";
import {UserprofileComponent} from "./component/userprofile/userprofile.component";

export const routes: Routes = [
  {path: '', component: LoginComponent },  // Startseite = LoginComponent
  {path: 'registration', component: RegistrationComponent},
  {path: 'two-factor-authentication', component: TwoFactorAuthenticationComponent},
  {path: 'ride-request-creation', component: RideRequestCreationComponent},
  {path: 'user-profiles', component: UserprofilesComponent},
  {path: 'userprofile/:id', component: UserprofileComponent}
];

@NgModule({
  imports: [RouterModule.forRoot(routes)],
  exports: [RouterModule]
})
export class AppRoutingModule {
}
