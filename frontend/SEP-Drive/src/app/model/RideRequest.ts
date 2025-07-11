import {CarClass} from "./CarClass";
import {User} from "./User";
import {RideRequestStatus} from "./RideRequestStatus";

export class RideRequest {
  public id : number = 0;
  public creationDate : Date = new Date(Date.now());
  public start : [number, number] = [NaN, NaN];
  public end : [number, number] = [NaN, NaN];
  public stops: [number, number][] = [];
  public carClass : CarClass = CarClass.SMALL;
  public isActive : boolean = false;
  public user : User = new User();
  public status : RideRequestStatus = RideRequestStatus.NOTACTIVE;

  isValid() : boolean {
    let stopsValid = true;

    for(let stop of this.stops) {
      if(isNaN(stop[0])) stopsValid = false;
    }

    return !isNaN(this.start[0]) && !isNaN(this.end[0]) && stopsValid;
  }
}
