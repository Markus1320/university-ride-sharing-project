import { ComponentFixture, TestBed } from '@angular/core/testing';

import { RideRequestCreationComponent } from './ride-request-creation.component';

describe('RideRequestCreationComponent', () => {
  let component: RideRequestCreationComponent;
  let fixture: ComponentFixture<RideRequestCreationComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [RideRequestCreationComponent]
    })
    .compileComponents();
    
    fixture = TestBed.createComponent(RideRequestCreationComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
