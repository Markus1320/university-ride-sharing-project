import { ComponentFixture, TestBed } from '@angular/core/testing';

import { RideProgressComponent } from './ride-progress.component';

describe('RideProgressComponent', () => {
  let component: RideProgressComponent;
  let fixture: ComponentFixture<RideProgressComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [RideProgressComponent]
    })
    .compileComponents();

    fixture = TestBed.createComponent(RideProgressComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
