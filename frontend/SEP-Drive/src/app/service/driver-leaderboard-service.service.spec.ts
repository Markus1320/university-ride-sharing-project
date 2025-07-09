import { TestBed } from '@angular/core/testing';

import { DriverLeaderboardServiceService } from './driver-leaderboard-service.service';

describe('DriverLeaderboardServiceService', () => {
  let service: DriverLeaderboardServiceService;

  beforeEach(() => {
    TestBed.configureTestingModule({});
    service = TestBed.inject(DriverLeaderboardServiceService);
  });

  it('should be created', () => {
    expect(service).toBeTruthy();
  });
});
