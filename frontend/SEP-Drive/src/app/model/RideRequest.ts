import {CarClass} from "./CarClass";
import {User} from "./User";

export class RideRequest {
  public id : number = 0;
  public creationDate : Date = new Date(Date.now());
  public start : [number, number] = [0, 0];
  public end : [number, number] = [0, 0];
  public carClass : CarClass = CarClass.SMALL;
  public isActive : boolean = false;
  public user : User = new User();
}
