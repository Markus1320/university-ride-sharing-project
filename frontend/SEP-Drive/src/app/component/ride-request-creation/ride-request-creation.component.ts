import {Component, OnInit} from '@angular/core';
import {RouteServiceService} from "../../service/route-service.service";
import {Address} from "../../model/Address";
import {CarClass} from "../../model/CarClass";
import {RideRequestServiceService} from "../../service/ride-request-service.service";

enum PointSelectionOption
{
  currentPosition =  'Aktueller Standort',
  address = 'Adresse',
  poi = 'Point of Interest',
  coordinates = 'Koordinaten'
}

class PointOfInterest
{
  public name : string = '';
  public coordinates : [number, number] = [0, 0];
}

@Component({
  selector: 'app-ride-request-creation',
  standalone: false,
  templateUrl: './ride-request-creation.component.html',
  styleUrl: './ride-request-creation.component.css'
})
export class RideRequestCreationComponent implements OnInit{
  currentRoute : any = null;

  currentStartSelectionOption : PointSelectionOption = PointSelectionOption.currentPosition;
  currentEndSelectionOption : PointSelectionOption = PointSelectionOption.address;

  startAddress : Address = new Address();
  endAddress : Address = new Address();

  pois : Map<string, PointOfInterest> = new Map<string, PointOfInterest>();
  currentStartPoi : string = '';
  currentEndPoi : string = '';

  startCoordinates : [number, number] = [0, 0];
  endCoordinates : [number, number] = [0, 0];

  carClass : CarClass = CarClass.SMALL;

  hasValidStart : boolean = false;
  hasValidEnd : boolean = false;
  hasRoute : boolean = false;

  protected readonly PointSelectionOption = PointSelectionOption;

  constructor(private routeService : RouteServiceService,
              private rideRequestService: RideRequestServiceService) {
  }

  ngOnInit() {
    let res = this.routeService.getTestRoute();

    res.subscribe((value) => this.currentRoute = value);

    this.routeService.getPOIs().subscribe((value) =>
    {
      if(value.features.length == 0) console.log('No POIs');
      for(let feature of value.features)
      {
        if(!feature.properties.osm_tags) return;

        console.log(feature);
        let poi = new PointOfInterest();
        poi.coordinates = feature.geometry.coordinates;
        poi.name = feature.properties.osm_tags.name;

        this.pois.set(poi.name, poi);
        console.log('Got POI: ' + poi.name);
      }
    });

    this.checkStart();
    this.checkEnd();
  }

  checkStart()
  {
    switch (this.currentStartSelectionOption)
    {
      case PointSelectionOption.currentPosition:
      {
        navigator.geolocation.getCurrentPosition((position) => {
          this.startCoordinates = [position.coords.longitude, position.coords.latitude];
          this.hasValidStart = true;
          this.checkRoute();
        }, () =>
        {
          this.hasValidStart = false;
          this.checkRoute();
        });
        break;
      }
      case PointSelectionOption.address:
      {
        if(!this.startAddress.isValid()) {
          this.hasValidStart = false;
          this.checkRoute();
          return;
        }

        this.routeService.getAddressCoordinates(this.startAddress).subscribe((value) => {
          if(value.features.length == 0)
          {
            this.hasValidStart = false;
            this.checkRoute();
            return;
          }

          this.startCoordinates = value.features[0].geometry.coordinates;
          this.hasValidStart = true;
          this.checkRoute();
        });
        break;
      }
      case PointSelectionOption.coordinates:
      {
        this.hasValidStart = true;
        this.checkRoute();
        break;
      }
      case PointSelectionOption.poi:
      {
        let poi = this.pois.get(this.currentStartPoi);
        if(poi == undefined)
        {
          this.hasValidStart = false;
          this.checkRoute();
          break;
        }

        this.startCoordinates = poi.coordinates;
        this.hasValidStart = true;
        this.checkRoute();
      }
    }
  }

  checkEnd()
  {
    switch (this.currentEndSelectionOption)
    {
      case PointSelectionOption.address:
      {
        if(!this.endAddress.isValid()) {
          this.hasValidEnd = false;
          this.checkRoute();
          return;
        }

        this.routeService.getAddressCoordinates(this.endAddress).subscribe((value) => {
          if(value.features.length == 0)
          {
            this.hasValidEnd = false;
            this.checkRoute();
            return;
          }

          this.endCoordinates = value.features[0].geometry.coordinates;
          this.hasValidEnd = true;
          this.checkRoute();
        });
        break;
      }
      case PointSelectionOption.coordinates:
      {
        this.hasValidEnd = true;
        this.checkRoute();
        break;
      }
      case PointSelectionOption.poi:
      {
        let poi = this.pois.get(this.currentEndPoi);
        if(poi == undefined)
        {
          this.hasValidEnd = false;
          this.checkRoute();
          break;
        }

        this.endCoordinates = poi.coordinates;
        this.hasValidEnd = true;
        this.checkRoute();
      }
    }
  }

  checkRoute()
  {
    if(!this.hasValidStart || !this.hasValidEnd)
    {
      this.hasRoute = false;
      return;
    }

    this.routeService.getRoute(this.startCoordinates, this.endCoordinates)
      .subscribe((route) =>
      {
        this.currentRoute = route;
        this.hasRoute = true;
      })
  }

  getStartOptions()
  {
    return Object.values(PointSelectionOption);
  }

  getEndOptions()
  {
    return Object.values(PointSelectionOption).filter((option) =>
      option != PointSelectionOption.currentPosition);
  }

  getPOIs()
  {
    return Array.from(this.pois.keys());
  }

  getCarClasses()
  {
    return Object.values(CarClass);
  }

  onCreateButtonClicked()
  {
    console.log("Start Coordinates: " + this.startCoordinates[0] + ", " + this.startCoordinates[1]);
    console.log("End Coordinates: " + this.endCoordinates[0] + ", " + this.endCoordinates[1]);
    console.log("Car Class: " + this.carClass);

    this.rideRequestService.createRideRequest(1, this.startCoordinates, this.endCoordinates, this.carClass);
  }
}
