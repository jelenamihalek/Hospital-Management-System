import { TestBed } from '@angular/core/testing';

import { BolnicaService } from './bolnica.service';

describe('BolnicaService', () => {
  let service: BolnicaService;

  beforeEach(() => {
    TestBed.configureTestingModule({});
    service = TestBed.inject(BolnicaService);
  });

  it('should be created', () => {
    expect(service).toBeTruthy();
  });
});
