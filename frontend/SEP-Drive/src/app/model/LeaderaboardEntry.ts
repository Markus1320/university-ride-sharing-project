import {User} from "./User";

export class LeaderboardEntry {
  public user : User = new User();
  public distance : number = 0;
  public rating : number = 0;
  public duration : number = 0;
  public rides : number = 0;
  public earnings : number = 0;
}
