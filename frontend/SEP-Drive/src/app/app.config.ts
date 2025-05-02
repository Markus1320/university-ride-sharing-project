import {ApplicationConfig, EnvironmentProviders} from '@angular/core';
import { provideRouter } from '@angular/router';

import { routes } from './app.routes';
import {RouteServiceService} from "./service/route-service.service";
import {provideHttpClient, withInterceptorsFromDi} from "@angular/common/http";

export const appConfig: ApplicationConfig = {
  providers: [provideRouter(routes), {provide: RouteServiceService}, provideHttpClient(withInterceptorsFromDi())]
};
