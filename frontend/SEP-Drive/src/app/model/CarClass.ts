export enum CarClass
{
  SMALL = 'Klein',
  MEDIUM = 'Mittel',
  DELUXE = 'Deluxe'
}

export function getCarClassPriceFactor(carClass : CarClass) : number {
  switch (carClass) {
    case CarClass.SMALL: return 1;
    case CarClass.MEDIUM: return 2;
    case CarClass.DELUXE: return 10;
  }

  return 0;
}
