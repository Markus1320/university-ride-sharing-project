import {Component, Input, output} from '@angular/core';
import {Address} from "../../model/Address";

@Component({
  selector: 'app-address-input',
  standalone: false,
  templateUrl: './address-input.component.html',
  styleUrl: './address-input.component.css'
})
export class AddressInputComponent {
  @Input() address : Address = new Address();

  focusOut = output<void>();

  onFocusOut()
  {
    if(!this.focusOut) return;

    this.focusOut.emit();
  }
}
