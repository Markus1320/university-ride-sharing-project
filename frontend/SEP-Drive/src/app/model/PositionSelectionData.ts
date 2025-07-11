import {Address} from "./Address";
import {PositionSelectionOption} from "./PositionSelectionOption";

export class PositionSelectionData {
  public selectedOption : PositionSelectionOption = PositionSelectionOption.CURRENTPOSITION;
  public poi : string = "";
  public address : Address = new Address();
  public coordinates : [number, number] = [0, 0];
}
