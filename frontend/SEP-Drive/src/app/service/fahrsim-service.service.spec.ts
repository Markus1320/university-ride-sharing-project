import { TestBed } from '@angular/core/testing';

import { FahrsimServiceService } from './fahrsim-service.service';

describe('FahrsimServiceService', () => {
  let service: FahrsimServiceService;

  beforeEach(() => {
    TestBed.configureTestingModule({});
    service = TestBed.inject(FahrsimServiceService);
  });

  it('should be created', () => {
    expect(service).toBeTruthy();
  });
});
