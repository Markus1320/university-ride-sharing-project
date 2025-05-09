import {NgModule} from '@angular/core';
import {BrowserModule} from '@angular/platform-browser';

import {AppComponent} from './app.component';
import {FormsModule} from "@angular/forms";
import { provideHttpClient, withInterceptorsFromDi } from "@angular/common/http";
import {LoginComponent} from "./component/login/login.component";
import {RegistrationComponent} from "./component/registration/registration.component";
import {UserprofilesComponent} from "./component/userprofiles/userprofiles.component";
import {MapComponent} from "./component/map/map.component";
import {RideRequestCreationComponent} from "./component/ride-request-creation/ride-request-creation.component";
import {UserServiceService} from "./service/user-service.service";
import {RouteServiceService} from "./service/route-service.service";
import {TwoFactorAuthenticationComponent} from "./component/two-factor-authentication/two-factor-authentication.component";
import {CommonModule} from "@angular/common";
import {AppRoutingModule} from "./app-routing.Module";
import {AddressInputComponent} from "./component/address-input/address-input.component";
import {UserprofileComponent} from "./component/userprofile/userprofile.component";

@NgModule({ declarations: [
    AppComponent,
    LoginComponent,
    RegistrationComponent,
    UserprofilesComponent,
    MapComponent,
    RideRequestCreationComponent,
    TwoFactorAuthenticationComponent,
    AddressInputComponent,
    UserprofileComponent
  ],
  bootstrap: [AppComponent],
  imports: [AppRoutingModule, BrowserModule,
    FormsModule, CommonModule],
  providers: [{provide: UserServiceService}, {provide: RouteServiceService}, provideHttpClient(withInterceptorsFromDi())] })
export class AppModule {
}
