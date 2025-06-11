import { ComponentFixture, TestBed } from '@angular/core/testing';

import { RideRequestOffersComponent } from './ride-request-offers.component';

describe('RideRequestOffersComponent', () => {
  let component: RideRequestOffersComponent;
  let fixture: ComponentFixture<RideRequestOffersComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [RideRequestOffersComponent]
    })
    .compileComponents();

    fixture = TestBed.createComponent(RideRequestOffersComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
