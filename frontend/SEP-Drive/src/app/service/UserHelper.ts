import {User} from "../model/User";
import {UserRole} from "../model/UserRole";
import {CarClass} from "../model/CarClass";

export function parseUser(userJSON : any) : User
{
  let user : User = Object.assign(new User(), userJSON);
  user.role = userJSON.role.toString() == 'CUSTOMER' ? UserRole.CUSTOMER : UserRole.DRIVER;
  user.profilePictureURL = "assets/ProfilePictureDummy.png";
  user.birthDate = new Date(userJSON.birthDate).toLocaleDateString();
  user.rating = roundNumber(user.rating, 1);

  if(userJSON.profilePictureFile != ''){
    user.profilePictureURL = userJSON.profilePictureFile;
  }

  if(userJSON.userId){
    user.id = userJSON.userId;
  }

  console.log(userJSON);
  if(user.role == UserRole.DRIVER) {
    user.totalDistance = roundNumber(userJSON.distanceDriver, 3);

    user.carClass =
      userJSON.carClass.toString() == "SMALL" ? CarClass.SMALL :
        userJSON.carClass.toString() == "MEDIUM" ? CarClass.MEDIUM :
          CarClass.DELUXE;
  }

  return user;
}

function roundNumber(value : number, decimalPlace : number) : number {
  const factor = Math.pow(10, decimalPlace);
  const rawValue = Math.floor(value * factor);
  return rawValue / factor;
}
