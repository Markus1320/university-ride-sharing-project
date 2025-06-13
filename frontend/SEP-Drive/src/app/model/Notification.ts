export class Notification {
  public msg : string = "Du hast eine Benachrichtigung bekommen";
  public route : string = "/userprofile/1";

  constructor(msg: string, route : string) {
    this.msg = msg;
    this.route = route;
  }
}
