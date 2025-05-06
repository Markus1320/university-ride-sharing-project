import {Component, OnInit} from '@angular/core';
import {UserServiceService} from "../../service/user-service.service";
import {User} from "../../model/User";
import {NgForOf} from "@angular/common";

@Component({
  selector: 'app-userprofiles',
  standalone: true,
  imports: [
    NgForOf
  ],
  templateUrl: './userprofiles.component.html',
  styleUrl: './userprofiles.component.css'
})
export class UserprofilesComponent implements OnInit {

  users : User[] = [];

  constructor(private userService : UserServiceService) {

  }

  ngOnInit() {
    this.userService.getUsers().subscribe((value) => {
      this.users = value;
      console.log(this.users);
    });
  }

  getDateAsString(date: Date) : string {
    return date.toLocaleDateString();
  }

}
