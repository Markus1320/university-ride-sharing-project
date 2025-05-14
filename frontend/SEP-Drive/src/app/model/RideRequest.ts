import {CarClass} from "./CarClass";

export class RideRequest {
  public start : [number, number] = [0, 0];
  public end : [number, number] = [0, 0];
  public carClass : CarClass = CarClass.SMALL;
  public isActive : boolean = false;
}
