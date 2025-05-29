import { ComponentFixture, TestBed } from '@angular/core/testing';

import { FahrsimComponent } from './fahrsim.component';

describe('FahrsimComponent', () => {
  let component: FahrsimComponent;
  let fixture: ComponentFixture<FahrsimComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [FahrsimComponent]
    })
    .compileComponents();

    fixture = TestBed.createComponent(FahrsimComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
