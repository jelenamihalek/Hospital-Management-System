import { Component, OnInit } from '@angular/core';
import { BolnicaService } from 'src/app/services/bolnica.service';

@Component({
  selector: 'app-bolnica',
  templateUrl: './bolnica.component.html',
  styleUrls: ['./bolnica.component.css']
})
export class BolnicaComponent implements OnInit {

  constructor(private service:BolnicaService){}

  ngOnInit(): void {
    this.loadData();
  }
//ovom metodom se subscribujemo na observable iz servisa
  public loadData(){
      this.service.getAllBolnice().subscribe(
        (data)=>{
          console.log(data);
        }
      ),
      (error:Error)=>{
        console.log(error.name+' '+error.message)
      }
  }
}
