import {Component, OnInit} from '@angular/core';
import {UserServiceService} from "../../service/user-service.service";
import {User} from "../../model/User";
import {Router} from "@angular/router";
import {UserRole} from "../../model/UserRole";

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
    const username = sessionStorage.getItem("username");
    const password = sessionStorage.getItem("password");

    if(!username || !password) return;

    this.userService.getUsers(username, password).subscribe((value) => {
      this.users = value;
      this.allUsers = value;
    });
  }

  //Usernames werden nach Searchtext gefiltert
  onSearchTextChanged() {
    this.users = this.allUsers.filter((value) => {
      return value.username.toLowerCase().includes(this.searchText.toLowerCase());
    });
  }

  protected readonly UserRole = UserRole;
}
