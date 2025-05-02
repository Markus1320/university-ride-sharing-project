import { Component } from '@angular/core';
import { RouterOutlet } from '@angular/router';
import {MapComponent} from "./component/map/map.component";
import {RideRequestCreationComponent} from "./component/ride-request-creation/ride-request-creation.component";

@Component({
  selector: 'app-root',
  standalone: true,
  imports: [RouterOutlet, RideRequestCreationComponent],
  templateUrl: './app.component.html',
  styleUrl: './app.component.css'
})
export class AppComponent {
  title = 'SEP-Drive';
}
