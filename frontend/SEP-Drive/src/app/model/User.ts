import {UserRole} from "./UserRole";
import {CarClass} from "./CarClass";

export class User {

  public id: number = 0;
  public firstName: string = "";
  public lastName: string = "";
  public username: string = "";
  public email: string = "";
  public password: string = "";
  public birthDate: string = "";
  public profilePictureURL: string = "";
  public profilePictureFile: string | null = null;
  public rating: number = 0;
  public totalRides: number = 0;
  public balance: number = 0.00;

  public otpCode: string = "";
  public otpExpiry: Date = new Date();
  public otpVerified: boolean = false;
  public role: UserRole = UserRole.CUSTOMER;

  public carClass : CarClass = CarClass.SMALL;

  public totalDistance : number = 0;

  public chatPartners: string[] = ["Max", "Bob"];

  getName() : string {
    return this.firstName + " " + this.lastName;
  }
}


