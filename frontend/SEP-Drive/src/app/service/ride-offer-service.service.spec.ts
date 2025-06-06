import { TestBed } from '@angular/core/testing';

import { RideOfferServiceService } from './ride-offer-service.service';

describe('RideOfferServiceService', () => {
  let service: RideOfferServiceService;

  beforeEach(() => {
    TestBed.configureTestingModule({});
    service = TestBed.inject(RideOfferServiceService);
  });

  it('should be created', () => {
    expect(service).toBeTruthy();
  });
});
