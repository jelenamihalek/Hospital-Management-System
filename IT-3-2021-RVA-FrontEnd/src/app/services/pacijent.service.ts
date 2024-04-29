import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable } from 'rxjs';

@Injectable({
  providedIn: 'root'
})
export class PacijentService {

  constructor(private httpClient:HttpClient) { }

  public getAllPacijenti():Observable<any>{
    return this.httpClient.get('http://localhost:8080/pacijent');
  }
}
