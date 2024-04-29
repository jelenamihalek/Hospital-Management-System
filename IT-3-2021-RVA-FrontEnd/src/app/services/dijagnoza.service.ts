import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable } from 'rxjs';

@Injectable({
  providedIn: 'root'
})
export class DijagnozaService {

  constructor(private httpClient:HttpClient) { }

  public getAllDijagnoze():Observable<any>{
    return this.httpClient.get('http://localhost:8080/dijagnoza');
  }
}
