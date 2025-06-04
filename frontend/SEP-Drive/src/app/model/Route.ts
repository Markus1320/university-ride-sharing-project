export class Route {
  public readonly routeJSON : any;

  constructor(routeJSON : any) {
    this.routeJSON = routeJSON;
  }

  public getDistance() : number {
    return this.routeJSON.features[0].properties.summary.distance / 1000;
  }

  public getDuration() : number {
    return this.routeJSON.features[0].properties.summary.duration;
  }
}
