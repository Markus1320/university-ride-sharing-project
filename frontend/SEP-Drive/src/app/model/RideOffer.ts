import {User} from "./User";
import {OfferStatus} from "./OfferStatus";

export class RideOffer {
  public id : number = 0;
  public rideRequestId : number = 0;
  public driver : User = new User();
  public active : boolean = false;
  public status : OfferStatus = OfferStatus.PENDING;
}
