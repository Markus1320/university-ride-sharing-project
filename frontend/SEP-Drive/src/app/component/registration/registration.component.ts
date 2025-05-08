import { Component } from '@angular/core';
import { Router } from "@angular/router";
import { User } from "../../model/User"
import { UserRole } from "../../model/UserRole"

@Component({
  selector: 'app-registration',
  standalone: false,
  templateUrl: './registration.component.html',
  styleUrl: './registration.component.css'
})
export class RegistrationComponent {

  user: User = new User()
  roles = Object.values(UserRole)

  constructor(private router : Router) {}

  errorMessage= '';
  successMessage = '';

  fileselect(event: Event) {
    const input = event.target as HTMLInputElement;
    if(input.files) {
      this.user.profilePictureFile = input.files[0];
    }
  }

  registrate() {
    console.log(this.user)
    this.router.navigate([''])
  }

}
