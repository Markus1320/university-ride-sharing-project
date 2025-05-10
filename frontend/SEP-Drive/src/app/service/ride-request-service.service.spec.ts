import { TestBed } from '@angular/core/testing';

import { RideRequestServiceService } from './ride-request-service.service';

describe('RideRequestServiceService', () => {
  let service: RideRequestServiceService;

  beforeEach(() => {
    TestBed.configureTestingModule({});
    service = TestBed.inject(RideRequestServiceService);
  });

  it('should be created', () => {
    expect(service).toBeTruthy();
  });
});
