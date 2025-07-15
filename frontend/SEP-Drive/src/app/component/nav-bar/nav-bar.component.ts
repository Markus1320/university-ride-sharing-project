import {Component, OnInit} from '@angular/core';
import {User} from "../../model/User";
import {UserServiceService} from "../../service/user-service.service";
import {Router} from "@angular/router";
import {Notification} from "../../model/Notification";
import {NotificationServiceService} from "../../service/notification-service.service";
import {RideOfferServiceService} from "../../service/ride-offer-service.service";
import {RideRequestServiceService} from "../../service/ride-request-service.service";
import {RideRequestStatus} from "../../model/RideRequestStatus";
import {UserRole} from "../../model/UserRole";

@Component({
  selector: 'app-nav-bar',
  standalone: false,
  templateUrl: './nav-bar.component.html',
  styleUrl: './nav-bar.component.css'
})
export class NavBarComponent implements OnInit{
  user : User | null = null;
  notifications : Notification[] = [];
  showNotificationsModal : boolean = false;
  unreadCount : number = 0;
  driverRole: UserRole = UserRole.DRIVER;

  constructor(private router : Router, private userService : UserServiceService,
              private notificationService : NotificationServiceService,
              private rideOfferService : RideOfferServiceService,
              private rideRequestService : RideRequestServiceService) {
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
      if(value.role == UserRole.CUSTOMER) this.updateUserNotifications();
      else this.updateDriverNotifications();
    });

    this.notificationService.getNewRideOffer().subscribe(this.onNewRideOffer.bind(this));
    this.notificationService.getRideRequestAccepted().subscribe(this.onRideRequestAccepted.bind(this));
    this.notificationService.getRideOfferAccepted().subscribe(this.onRideOfferAccepted.bind(this));
    this.notificationService.getRideOfferWithdrawn().subscribe(this.onRideOfferWithdrawn.bind(this));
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
      this.notificationService.onLogout();
      this.router.navigate(['']);
    });
  }

  clearSessionStorage(){
    sessionStorage.removeItem('id');
    sessionStorage.removeItem('username');
    sessionStorage.removeItem('password');
  }

  openNotificationsModal() {
    this.showNotificationsModal = true;
  }

  closeNotificationsModal() {
    this.showNotificationsModal = false;
  }

  updateUserNotifications() {
    const username = sessionStorage.getItem("username");
    const password = sessionStorage.getItem("password");

    if(!username || !password) return;

    this.rideRequestService.getActive(username, password).subscribe((rideRequest) => {
      this.notifications = [];
      if(rideRequest.status == RideRequestStatus.ACCEPTED) return;
      this.rideOfferService.getOffers(username, password, rideRequest.id).subscribe((offers) => {
        for(let offer of offers) {
          const notification =
            new Notification("Du hast ein Angebot von " + offer.driver.username + " bekommen!",
              "/ride-request");
          this.notifications.push(notification);
        }
      })
    });
  }

  updateDriverNotifications() {
    const username = sessionStorage.getItem("username");
    const password = sessionStorage.getItem("password");

    if(!username || !password) return;

    this.rideRequestService.getActive(username, password).subscribe((rideRequest) => {
      if (rideRequest.status == RideRequestStatus.ACCEPTED) this.notifications = [new Notification(
        "Dein Angebot wurde Angenommen!",
        "/ride-request"
      )];
    });
  }

  onNotificationClicked(notification : Notification) {
    this.unreadCount--;
    this.closeNotificationsModal();
  }

  onNotificationsModalClicked(event : MouseEvent) {
    event.stopPropagation();
  }

  onNewRideOffer() {
    if(this.user?.role == UserRole.DRIVER) return;

    this.updateUserNotifications();
  }

  onRideRequestAccepted() {
    if(this.user?.role == UserRole.DRIVER) return;

    this.updateUserNotifications();
  }

  onRideOfferAccepted() {
    if(this.user?.role == UserRole.CUSTOMER) return;

    this.updateDriverNotifications();
  }

  onRideOfferWithdrawn() {
    if(this.user?.role == UserRole.DRIVER) return;

    this.updateUserNotifications();
  }
}
