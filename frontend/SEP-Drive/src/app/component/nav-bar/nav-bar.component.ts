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
    if(id == undefined) {
      this.user = null;
      return;
    }

    this.userService.getUser(parseInt(id)).subscribe((value) => {
      this.user = value;
    });
  }

  onLogoutButtonClicked(){
    this.userService.logout().subscribe(() => {
      sessionStorage.removeItem('id');
      sessionStorage.removeItem('username');
      sessionStorage.removeItem('password');
      this.router.navigate(['']);
    });
  }
}
