import {RouterModule, Routes} from "@angular/router";
import {LoginComponent} from "./component/login/login.component";
import {RegistrationComponent} from "./component/registration/registration.component";
import {UserprofilesComponent} from "./component/userprofiles/userprofiles.component";
import {NgModule} from "@angular/core";
import {UserprofileComponent} from "./component/userprofile/userprofile.component";
import {RideRequestComponent} from "./component/ride-request/ride-request.component";
import {ChatComponent} from "./component/chat/chat.component";
import {RideRequestSelectionComponent} from "./component/ride-request-selection/ride-request-selection.component";
import { RideProgressComponent } from "./component/ride-progress/ride-progress.component";
import {DriverLeaderboardComponent} from "./component/driver-leaderboard/driver-leaderboard.component";
import {StatisticsComponent} from "./component/statistics/statistics.component";

export const routes: Routes = [
  {path: '', component: LoginComponent },  // Startseite = LoginComponent
  {path: 'registration', component: RegistrationComponent},
  {path: 'ride-request', component: RideRequestComponent},
  {path: 'user-profiles', component: UserprofilesComponent},
  {path: 'userprofile/:id', component: UserprofileComponent},
  {path: 'chat', component: ChatComponent},
  {path: 'leaderboard', component: DriverLeaderboardComponent},
  {path: 'statistics', component: StatisticsComponent},
];

@NgModule({
  imports: [RouterModule.forRoot(routes, { useHash: true })],
  exports: [RouterModule]
})
export class AppRoutingModule {
}

