import {Component, OnInit} from '@angular/core';
import {UserServiceService} from "../../service/user-service.service";
import {User} from "../../model/User";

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

  constructor(private userService : UserServiceService) {

  }

  ngOnInit() {
    this.userService.getUsers().subscribe((value) => {
      this.users = value;
      this.allUsers = value;
      console.log(this.users);
    });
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
