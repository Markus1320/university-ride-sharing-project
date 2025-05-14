export class RouteChangedEvent{
  public start : [number, number] = [0, 0];
  public end : [number, number] = [0, 0];

  constructor(start : [number, number], end: [number, number]) {
    this.start = start;
    this.end = end;
  }
}
