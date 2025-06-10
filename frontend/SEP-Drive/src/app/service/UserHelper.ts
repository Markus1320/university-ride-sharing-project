import {User} from "../model/User";
import {UserRole} from "../model/UserRole";
import {CarClass} from "../model/CarClass";

export function parseUser(userJSON : any) : User
{
  let user : User = Object.assign(new User(), userJSON);
  user.role = userJSON.role.toString() == 'CUSTOMER' ? UserRole.CUSTOMER : UserRole.DRIVER;
  user.profilePictureURL = "assets/ProfilePictureDummy.png";
  user.birthDate = new Date(userJSON.birthDate).toLocaleDateString();
  let rawRating = Math.floor(user.rating * 10);
  user.rating = rawRating / 10;

  if(userJSON.profilePictureFile != ''){
    user.profilePictureURL = userJSON.profilePictureFile;
  }

  if(userJSON.userId){
    user.id = userJSON.userId;
  }

  console.log(userJSON);
  if(user.role == UserRole.DRIVER) {
    user.carClass =
      userJSON.carClass.toString() == "SMALL" ? CarClass.SMALL :
        userJSON.carClass.toString() == "MEDIUM" ? CarClass.MEDIUM :
          CarClass.DELUXE;
  }

  return user;
}
