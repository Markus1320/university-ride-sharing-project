import { ComponentFixture, TestBed } from '@angular/core/testing';

import { RideRequestActiveComponent } from './ride-request-active.component';

describe('RideRequestActiveComponent', () => {
  let component: RideRequestActiveComponent;
  let fixture: ComponentFixture<RideRequestActiveComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [RideRequestActiveComponent]
    })
    .compileComponents();

    fixture = TestBed.createComponent(RideRequestActiveComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
