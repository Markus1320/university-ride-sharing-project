import { Component } from '@angular/core';
import { Router } from "@angular/router";
import { User } from "../../model/User"
import { UserRole } from "../../model/UserRole"
import { CarClass} from "../../model/CarClass";
import { UserServiceService} from "../../service/user-service.service";

@Component({
  selector: 'app-registration',
  standalone: false,
  templateUrl: './registration.component.html',
  styleUrl: './registration.component.css'
})
export class RegistrationComponent {

  user: User = new User()
  roles = Object.values(UserRole)
  carClasses = Object.values(CarClass)

  constructor(private router : Router, private userservice: UserServiceService) {}

  errorMessage= '';

  fileselect(event: Event) {
    const input = event.target as HTMLInputElement;
    if(input.files && input.files.length > 0) {
      const file = input.files[0];
      const type = file.type

      if (file.size > 500*1024) {
        input.value = '';
        alert("Die Datei ist zu groß. Bitte lade ein Bild unter 500 KB hoch")
        return;
      }

      const reader = new FileReader();
      reader.onload = () => {
        this.user.profilePictureFile = "data:" + type + ";base64," +  (reader.result as string).split(',')[1];
      }
      reader.readAsDataURL(file);
    }
  }

  registrate() {
    const birthDateFormatted = new Date(this.user.birthDate).toISOString().split('T')[0];
    console.log(this.user)
    this.userservice.register({
      username: this.user.username,
      email: this.user.email,
      password: this.user.password,
      firstName: this.user.firstName,
      lastName: this.user.lastName,
      birthDate: birthDateFormatted,
      userRole: this.user.role,
      carClass: this.user.carClass,
      profilePictureFile: this.user.profilePictureFile
    }).subscribe({
      next: () => {this.router.navigate([''])},
      error: error => {this.errorMessage = error.error }
    })
  }

  shouldShowCarClass() {
    return this.user.role=="Fahrer"
  }

}
