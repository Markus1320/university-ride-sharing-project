import {Component, EventEmitter, forwardRef, Input, OnInit, Output} from '@angular/core';
import { PositionSelectionOption } from "../../model/PositionSelectionOption";
import { PointOfInterest } from "../../model/PointOfInterest";
import { Address } from "../../model/Address";
import { RouteServiceService } from "../../service/route-service.service";
import { HttpErrorResponse } from "@angular/common/module.d-CnjH8Dlt";
import {ControlValueAccessor, NG_VALUE_ACCESSOR} from "@angular/forms";
import {error} from "@angular/compiler-cli/src/transformers/util";
import {PositionSelectionData} from "../../model/PositionSelectionData";

@Component({
  selector: 'app-position-selection',
  standalone: false,
  providers: [{provide: NG_VALUE_ACCESSOR, useExisting: forwardRef(() => PositionSelectionComponent), multi: true}],
  templateUrl: './position-selection.component.html',
  styleUrl: './position-selection.component.css'
})
export class PositionSelectionComponent implements OnInit, ControlValueAccessor {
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

  currentPosition: [number, number] = [NaN, NaN];

  data : PositionSelectionData = new PositionSelectionData();
  onChange = (t : any) => {};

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
          else this.registerPOIs(value);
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
        if (this.data.selectedOption == PositionSelectionOption.CURRENTPOSITION)
          this.onOptionChanged(false);
      }, () => {
        this.currentPosition = [NaN, NaN];
        if (this.data.selectedOption == PositionSelectionOption.CURRENTPOSITION) this.onOptionChanged();
      });
    }

    this.data.selectedOption = this.firstSelectedOption;
    this.onOptionChanged(false);
  }

  onOptionChanged(onChange : boolean = true) {
    switch (this.data.selectedOption) {
      case PositionSelectionOption.CURRENTPOSITION: {
        if (isNaN(this.currentPosition[0]))
          this.positionError.emit("Aktuelle Position nicht verfügbar, überprüfen sie ihre Einstellungen");
        else {
          this.positionChange.emit(this.currentPosition);
          this.positionChangeLabel.emit("Aktueller Standort");
        }

        break;
      }
      case PositionSelectionOption.ADDRESS: {
        this.onAddressChanged(onChange);
        break;
      }
      case PositionSelectionOption.POI: {
        this.onPOIChanged(onChange);
        break;
      }
      case PositionSelectionOption.COORDINATES: {
        this.onCoordinatesChanged(onChange);
        break;
      }
    }
  }

  onAddressChanged(callOnChange : boolean = true) {
    if (!this.data.address.isValid()) {
      this.positionError.emit("Die Adresseingabe ist nicht korrekt!");
      if(callOnChange) this.onChange(this.data);
      return;
    }
    this.routeService.getAddressCoordinates(this.data.address).subscribe({
      next: (coords) => {
        this.positionChange.emit(coords);
        this.positionChangeLabel.emit(this.data.address.toString());
        if(callOnChange) this.onChange(this.data)
      },
      error: (error: Error) => {
        this.positionError.emit(error.message);
        if(callOnChange) this.onChange(this.data);
      }
    });
  }

  onPOIChanged(callOnChange : boolean = true) {
    if (!this.pois.has(this.data.poi)) {
      this.positionError.emit("Ausgewähltes POI existiert nicht!");
      if(callOnChange) this.onChange(this.data);
      return;
    }

    let poi = this.pois.get(this.data.poi) as PointOfInterest;
    this.positionChange.emit(poi.coordinates);
    this.positionChangeLabel.emit(poi.name);
    if(callOnChange) this.onChange(this.data);
  }

  onCoordinatesChanged(callOnChange : boolean = true) {
    this.positionChange.emit(this.data.coordinates);
    if(callOnChange) this.onChange(this.data);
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

  registerOnChange(fn: any): void {
    this.onChange = fn;
  }

  registerOnTouched(fn: any): void {
  }

  writeValue(obj: any): void {
    if(obj == null) this.data = new PositionSelectionData();
    else this.data = obj;

    this.data.selectedOption = this.firstSelectedOption;
    this.onOptionChanged(false);
  }
}
