import { Component, OnInit} from '@angular/core';
import {ActivatedRoute, Router} from "@angular/router";
import {User} from "../../model/User";
import {UserServiceService} from "../../service/user-service.service";
import {UserRole} from "../../model/UserRole";

@Component({
  selector: 'app-userprofile',
  standalone: false,
  templateUrl: './userprofile.component.html',
  styleUrl: './userprofile.component.css'
})
export class UserprofileComponent implements OnInit {

  id: number = 0;
  user : User = new User();
  constructor(private router: ActivatedRoute, private userService : UserServiceService) {
  }

  ngOnInit() {
  const username = sessionStorage.getItem("username");
  const password = sessionStorage.getItem("password");

  if(!username || !password) return;

    this.router.params.subscribe(params => {
      this.id = params['id'];
      this.userService.getUser(username, password, this.id).subscribe((value: User) => {
        this.user = value;
      });
    });
  }

  getDateAsString(date: Date) : string {
    return new Date(date).toLocaleDateString();
  }

}
