import {Component, OnInit} from '@angular/core';
import {User} from "../../model/User";
import {UserServiceService} from "../../service/user-service.service";
import {Router} from "@angular/router";

@Component({
  selector: 'app-nav-bar',
  standalone: false,
  templateUrl: './nav-bar.component.html',
  styleUrl: './nav-bar.component.css'
})
export class NavBarComponent implements OnInit{
  user : User | null = null;

  constructor(private router : Router, private userService : UserServiceService) {
  }

  ngOnInit() {
    let id = sessionStorage.getItem('id');
    const username = sessionStorage.getItem("username");
    const password = sessionStorage.getItem("password");

    if(!username || !password) return;

    if(id == undefined) {
      this.user = null;
      return;
    }

    this.userService.getUser(username, password, parseInt(id)).subscribe((value) => {
      this.user = value;
    });
  }

  onLogoutButtonClicked(){
    const username = sessionStorage.getItem('username');
    const password = sessionStorage.getItem('password');

    if(username == undefined || password == undefined){
      this.clearSessionStorage();
      this.router.navigate(['']);
      return;
    }

    this.userService.logout(username, password).subscribe(() => {
      this.clearSessionStorage();
      this.router.navigate(['']);
    });
  }

  clearSessionStorage(){
    sessionStorage.removeItem('id');
    sessionStorage.removeItem('username');
    sessionStorage.removeItem('password');
  }
}
