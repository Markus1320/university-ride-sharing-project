import { ComponentFixture, TestBed } from '@angular/core/testing';

import { FahrsimLiveChangeComponent } from './fahrsim-live-change.component';

describe('FahrsimLiveChangeComponent', () => {
  let component: FahrsimLiveChangeComponent;
  let fixture: ComponentFixture<FahrsimLiveChangeComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [FahrsimLiveChangeComponent]
    })
    .compileComponents();

    fixture = TestBed.createComponent(FahrsimLiveChangeComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
