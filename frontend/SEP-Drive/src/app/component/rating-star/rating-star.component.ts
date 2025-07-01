import {Component, Input} from '@angular/core';

@Component({
  selector: 'app-rating-star',
  standalone: false,
  templateUrl: './rating-star.component.html',
  styleUrl: './rating-star.component.css'
})
export class RatingStarComponent {
  @Input()
  rating : number = 2.3;
}
