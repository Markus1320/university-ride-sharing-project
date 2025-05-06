export class User {

  public id: number = 0;
  public firstName: string = "";
  public lastName: string = "";
  public username: string = "";
  public email: string = "";
  public password: string = "";
  public birthDate: Date = new Date();
  public profilePictureURL: string = "";
  public rating: number = 0;
  public totalRides: number = 0;

  public otpCode: string = "";
  public otpExpiry: Date = new Date();
  public otpVerified: boolean = false;
  public role: UserRole = UserRole.CUSTOMER;
}

export enum UserRole {
  CUSTOMER= "Kunde", DRIVER = "Fahrer"
}
