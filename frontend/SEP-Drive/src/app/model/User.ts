export class User {

  public firstname: string = "";
  public lastname: string = "";
  public username: string = "";
  public email: string = "";
  public birthdate: Date = new Date();
  public ratingsum: number = 0;
  public ratingcount: number = 0;

  public getRating() : number {
    return this.ratingsum / this.ratingcount;
  }
}
