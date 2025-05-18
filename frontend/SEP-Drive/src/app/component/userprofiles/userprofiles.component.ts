import {Component, OnInit} from '@angular/core';
import {UserServiceService} from "../../service/user-service.service";
import {User} from "../../model/User";
import {Router} from "@angular/router";

@Component({
  selector: 'app-userprofiles',
  standalone: false,
  templateUrl: './userprofiles.component.html',
  styleUrl: './userprofiles.component.css'
})
export class UserprofilesComponent implements OnInit {

  allUsers : User[] = [];

  users: User[] = [];
  searchText: string = "";

  constructor(private userService : UserServiceService, private router: Router) {

  }

  ngOnInit() {
    const username = sessionStorage.getItem("username");
    const password = sessionStorage.getItem("password");

    if(!username || !password) return;

    this.userService.getUsers(username, password).subscribe((value) => {
      this.users = value;
      this.allUsers = value;
      console.log(this.users);
    });
  }

  onUserNameClicked(id: number) {
    console.log("clicked");
    this.router.navigate(['/userprofile', id]);
  }

  onSearchTextChanged() {
    this.users = this.allUsers.filter((value) => {
      return value.username.includes(this.searchText);
    });
  }

  getDateAsString(date: Date) : string {
    return new Date(date).toLocaleDateString();
  }
}
