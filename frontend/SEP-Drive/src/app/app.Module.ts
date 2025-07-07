import { NgModule } from '@angular/core';
import { BrowserModule } from '@angular/platform-browser';

import { AppComponent } from './app.component';
import { FormsModule } from "@angular/forms";
import { provideHttpClient, withInterceptorsFromDi } from "@angular/common/http";
import { LoginComponent } from "./component/login/login.component";
import { RegistrationComponent } from "./component/registration/registration.component";
import { UserprofilesComponent } from "./component/userprofiles/userprofiles.component";
import { MapComponent } from "./component/map/map.component";
import { RideRequestCreationComponent } from "./component/ride-request-creation/ride-request-creation.component";
import { UserServiceService } from "./service/user-service.service";
import { RouteServiceService } from "./service/route-service.service";
import { CommonModule } from "@angular/common";
import { AppRoutingModule } from "./app-routing.Module";
import { AddressInputComponent } from "./component/address-input/address-input.component";
import { RideRequestServiceService } from "./service/ride-request-service.service";
import { UserprofileComponent } from "./component/userprofile/userprofile.component";
import { NavBarComponent } from "./component/nav-bar/nav-bar.component";
import { RideRequestComponent } from "./component/ride-request/ride-request.component";
import { FahrsimComponent } from './component/fahrsim/fahrsim.component';
import { FahrsimServiceService } from './service/fahrsim-service.service';
import { RideRequestSelectionComponent } from "./component/ride-request-selection/ride-request-selection.component";
import { PositionSelectionComponent } from "./component/position-selection/position-selection.component";
import { RatingComponent } from "./component/rating/rating.component";
import { RideOfferServiceService } from "./service/ride-offer-service.service";
import { RideHistoryComponent } from "./component/ride-history/ride-history.component";
import { RideRequestOffersComponent } from "./component/ride-request-offers/ride-request-offers.component";
import { RideProgressComponent } from './component/ride-progress/ride-progress.component';
import { NotificationServiceService } from "./service/notification-service.service";
import { ChatComponent } from "./component/chat/chat.component";
import { RatingStarComponent } from "./component/rating-star/rating-star.component";
import { NgxChartsModule } from "@swimlane/ngx-charts";
import { DriverLeaderboardComponent } from "./component/driver-leaderboard/driver-leaderboard.component";
import { StatisticsComponent } from "./component/statistics/statistics.component";
import { StatisticsServiceService } from "./service/statistics-service.service";
import { DragDropModule } from '@angular/cdk/drag-drop';
import { FahrsimLiveChangeComponent } from './component/fahrsim-live-change/fahrsim-live-change.component';

@NgModule({
  declarations: [
    AppComponent,
    LoginComponent,
    RegistrationComponent,
    UserprofilesComponent,
    MapComponent,
    RideRequestCreationComponent,
    AddressInputComponent,
    UserprofileComponent,
    NavBarComponent,
    RideRequestComponent,
    FahrsimComponent,
    FahrsimLiveChangeComponent,
    RideProgressComponent,
    RideRequestSelectionComponent,
    PositionSelectionComponent,
    RatingComponent,
    RideHistoryComponent,
    RideRequestOffersComponent,
    ChatComponent,
    RatingStarComponent,
    DriverLeaderboardComponent,
    StatisticsComponent
  ],
  bootstrap: [AppComponent],
  imports: [AppRoutingModule, BrowserModule,
    FormsModule, CommonModule, NgxChartsModule, DragDropModule],
  providers: [
    { provide: UserServiceService },
    { provide: RouteServiceService },
    { provide: RideRequestServiceService },
    { provide: RideOfferServiceService },
    { provide: NotificationServiceService },
    { provide: StatisticsServiceService },
    { provide: FahrsimServiceService },
    provideHttpClient(withInterceptorsFromDi())
  ]
})
export class AppModule {
}
