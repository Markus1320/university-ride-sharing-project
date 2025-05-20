export class Address
{
  public plz : string = '';
  public city : string = '';
  public street : string = '';
  public houseNumber : string = '';

  public isValid() : boolean
  {
    return this.plz.length == 5 &&
      this.city != '' &&
      this.street != '' &&
      this.houseNumber != '';
  }

  toString() : string
  {
    return this.street + ' ' + this.houseNumber.toString() + ', ' +
      this.plz.toString() + ' ' + this.city + ', Germany';
  }
}
