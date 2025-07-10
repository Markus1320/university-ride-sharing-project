import { Component, EventEmitter, Input, OnInit, Output, output } from '@angular/core';
import { PositionSelectionOption } from "../../model/PositionSelectionOption";
import { PointOfInterest } from "../../model/PointOfInterest";
import { Address } from "../../model/Address";
import { RouteServiceService } from "../../service/route-service.service";
import { HttpErrorResponse } from "@angular/common/module.d-CnjH8Dlt";

@Component({
  selector: 'app-position-selection',
  standalone: false,
  templateUrl: './position-selection.component.html',
  styleUrl: './position-selection.component.css'
})
export class PositionSelectionComponent implements OnInit {
  @Output()
  positionChange = new EventEmitter<[number, number]>();
  @Output()
  positionError = new EventEmitter<string>();
  @Output()
  positionChangeLabel = new EventEmitter<string>();
  @Input()
  excludedSelectionOptions: PositionSelectionOption[] = [];

  @Input()
  firstSelectedOption: PositionSelectionOption = PositionSelectionOption.CURRENTPOSITION;

  pois: Map<string, PointOfInterest> = new Map<string, PointOfInterest>();

  currentOption: PositionSelectionOption = PositionSelectionOption.CURRENTPOSITION;

  currentPosition: [number, number] = [NaN, NaN];
  currentAddress: Address = new Address();
  selectedPOI: string = "";
  currentCoordinates: [number, number] = [0, 0];


  @Input()
  searchPoint: [number, number] = [7.011384, 51.462302];
  datalistId: string = 'ride-request-creation-start-poi-list' + Math.random().toString();
  constructor(private routeService: RouteServiceService) {
  }

  ngOnInit() {
    this.routeService.getPOIs(this.searchPoint).subscribe({
      next:
        (value) => {
          if (value.length == 0) {
            this.registerPOIs(this.routeService.getDefaultPOIs());
          }
          this.registerPOIs(value);
          console.log(this.pois)
        },
      error:
        (error: HttpErrorResponse) => {
          console.log(error.error);
          this.registerPOIs(this.routeService.getDefaultPOIs());
        }
    });

    if (!this.excludedSelectionOptions.includes(PositionSelectionOption.CURRENTPOSITION)) {
      navigator.geolocation.getCurrentPosition((position) => {
        this.currentPosition = [position.coords.longitude, position.coords.latitude];
        if (this.currentOption == PositionSelectionOption.CURRENTPOSITION)
          this.onOptionChanged();
      }, () => {
        this.currentPosition = [NaN, NaN];
        if (this.currentOption == PositionSelectionOption.CURRENTPOSITION) this.onOptionChanged();
      });
    }

    this.currentOption = this.firstSelectedOption;
    this.onOptionChanged();
  }

  onOptionChanged() {
    switch (this.currentOption) {
      case PositionSelectionOption.CURRENTPOSITION: {
        if (isNaN(this.currentPosition[0]))
          this.positionError.emit("Aktuelle Position nicht verfügbar, überprüfen sie ihre einstellungen");
        else {
          this.positionChange.emit(this.currentPosition);
          this.positionChangeLabel.emit("Aktueller Standort");
        }

        break;
      }
      case PositionSelectionOption.ADDRESS: {
        this.onAddressChanged();
        break;
      }
      case PositionSelectionOption.POI: {
        this.onPOIChanged();
        break;
      }
      case PositionSelectionOption.COORDINATES: {
        this.onCoordinatesChanged();
        break;
      }
    }
  }

  onAddressChanged() {
    if (!this.currentAddress.isValid()) {
      this.positionError.emit("Die Adresseingabe ist nicht korrekt!");
      return;
    }
    this.routeService.getAddressCoordinates(this.currentAddress).subscribe({
      next: (coords) => {
        this.positionChange.emit(coords);
        this.positionChangeLabel.emit(this.currentAddress.toString());
      },
      error: (error: Error) => {
        this.positionError.emit(error.message);
      }
    });
  }

  onPOIChanged() {
    if (!this.pois.has(this.selectedPOI)) {
      this.positionError.emit("Ausgewähltes POI existiert nicht!");
      return;
    }

    let poi = this.pois.get(this.selectedPOI) as PointOfInterest;
    this.positionChange.emit(poi.coordinates);
    this.positionChangeLabel.emit(poi.name);
  }

  onCoordinatesChanged() {
    this.positionChange.emit(this.currentCoordinates);
  }

  registerPOIs(pois: PointOfInterest[]) {
    for (let poi of pois) {
      this.pois.set(poi.name, poi);
    }
  }

  getOptions() {
    let excludedOptions: string[] = this.excludedSelectionOptions.map((option: PositionSelectionOption) => {
      return option.toString();
    });

    return Object.values(PositionSelectionOption).filter((option) => {
      return !excludedOptions.includes(option);
    });
  }

  getPOIs() {
    return this.pois.keys();
  }

  protected readonly PointSelectionOption = PositionSelectionOption;
}
