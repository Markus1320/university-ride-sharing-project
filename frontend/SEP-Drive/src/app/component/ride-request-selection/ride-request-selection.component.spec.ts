import { ComponentFixture, TestBed } from '@angular/core/testing';

import { RideRequestSelectionComponent } from './ride-request-selection.component';

describe('RideRequestSelectionComponent', () => {
  let component: RideRequestSelectionComponent;
  let fixture: ComponentFixture<RideRequestSelectionComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [RideRequestSelectionComponent]
    })
    .compileComponents();

    fixture = TestBed.createComponent(RideRequestSelectionComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
