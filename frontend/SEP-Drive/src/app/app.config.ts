import {ApplicationConfig} from '@angular/core';
import { provideRouter } from '@angular/router';

import { routes } from './app.routes';
import {RouteServiceService} from "./service/route-service.service";
import {provideHttpClient, withInterceptorsFromDi} from "@angular/common/http";
import {UserServiceService} from "./service/user-service.service";

export const appConfig: ApplicationConfig = {
  providers: [provideRouter(routes), {provide: RouteServiceService}, {provide: UserServiceService}, provideHttpClient(withInterceptorsFromDi())]
};
