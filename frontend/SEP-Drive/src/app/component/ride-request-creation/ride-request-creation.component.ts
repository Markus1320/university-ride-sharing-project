import {Component, OnInit} from '@angular/core';
import {MapComponent} from "../map/map.component";
import {RouteServiceService} from "../../service/route-service.service";
import {provideHttpClient, withInterceptorsFromDi} from "@angular/common/http";

@Component({
  selector: 'app-ride-request-creation',
  standalone: true,
  imports: [MapComponent],
  templateUrl: './ride-request-creation.component.html',
  styleUrl: './ride-request-creation.component.css'
})
export class RideRequestCreationComponent implements OnInit{
  currentRoute : any = null;

  constructor(private routeService : RouteServiceService) {
  }

  ngOnInit() {
    let res = this.routeService.getRoute();

    res.subscribe((value) => this.currentRoute = value);
  }
}
