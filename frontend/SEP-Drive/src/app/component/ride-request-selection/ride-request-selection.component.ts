import {Component, OnInit} from '@angular/core';
import {RideRequest} from "../../model/RideRequest";
import {CarClass} from "../../model/CarClass";
import {PointSelectionOption} from "../../model/PointSelectionOption";
import {Address} from "../../model/Address";
import {PointOfInterest} from "../../model/PointOfInterest";
import {HttpErrorResponse} from "@angular/common/module.d-CnjH8Dlt";
import {RouteServiceService} from "../../service/route-service.service";
import {User} from "../../model/User";

@Component({
  selector: 'app-ride-request-selection',
  standalone: false,
  templateUrl: './ride-request-selection.component.html',
  styleUrl: './ride-request-selection.component.css'
})
export class RideRequestSelectionComponent implements OnInit {

  rideRequests: RideRequest[] = [];
  currentStartSelectionOption: PointSelectionOption = PointSelectionOption.currentPosition;
  startAddress: Address = new Address();
  pois : Map<string, PointOfInterest> = new Map<string, PointOfInterest>();
  currentStartPoi : string = "";
  coordinates : [number, number] = [0, 0];

  constructor(private routeService : RouteServiceService) {
  }

  ngOnInit() {

    //TODO Fahrtanfragen vom Backend abfragen
    this.rideRequests = [
      Object.assign(new RideRequest(), {
        start: [5,6],
        end: [6,7],
        carClass: CarClass.MEDIUM,
        isActive: true,
        user: Object.assign(new User(), {
          firstName: "Erika",
          lastName: "Mustermann",
          rating: 2.5
        })
      }),
      Object.assign(new RideRequest(), {
        start: [3,4],
        end: [7,9],
        carClass: CarClass.DELUXE,
        isActive: true,
        user: Object.assign(new User(), {
          firstName: "Max",
          lastName: "Mustermann",
          rating: 2.5
        })
      }),
    ]

    this.routeService.getPOIs().subscribe({
      next:
        (value) => {
          this.registerPOIs(value);
        },
      error:
        (error : HttpErrorResponse) => {
          this.registerPOIs(this.routeService.getDefaultPOIs());
        }
    });

  }

  registerPOIs(value : any)
  {
    if(value.features.length == 0) console.log('No POIs');
    for(let feature of value.features)
    {
      if(!feature.properties.osm_tags) return;

      let poi = new PointOfInterest();
      poi.coordinates = feature.geometry.coordinates;
      poi.name = feature.properties.osm_tags.name;

      this.pois.set(poi.name, poi);
    }
  }

  getPOIs() {
    return this.pois.keys();
  }

  getStartOptions() {
    return Object.values(PointSelectionOption);
  }

  updateStart() {
    console.log(this.startAddress.city);
  }

  protected readonly PointSelectionOption = PointSelectionOption;
}


