export class Address
{
  public plz : number = 0;
  public city : string = '';
  public street : string = '';
  public houseNumber : number = 0;

  public isValid() : boolean
  {
    return this.plz.toString().length == 5 &&
      this.city != '' &&
      this.street != '' &&
      this.houseNumber > 0;
  }

  toString() : string
  {
    return this.street + ' ' + this.houseNumber.toString() + ', ' +
      this.plz.toString() + ' ' + this.city + ', Germany';
  }
}
