import { Component, OnDestroy, OnInit } from '@angular/core';
import { MatTableDataSource } from '@angular/material/table';
import { Subscription } from 'rxjs';
import { Dijagnoza } from 'src/app/models/dijagnoza';
import { DijagnozaService } from 'src/app/services/dijagnoza.service';

@Component({
  selector: 'app-dijagnoza',
  templateUrl: './dijagnoza.component.html',
  styleUrls: ['./dijagnoza.component.css']
})
export class DijagnozaComponent implements OnInit,OnDestroy {

  displayedColumns=['id','naziv','opis','oznaka','actions'];
  dataSource!:MatTableDataSource<Dijagnoza>;
  subscription!:Subscription;
  constructor(private service:DijagnozaService){}
  ngOnDestroy(): void {
   this.subscription.unsubscribe();
  }

  ngOnInit(): void {
    this.loadData();
  }
//ovom metodom se subscribujemo na observable iz servisa
  public loadData(){
      this.subscription=this.service.getAllDijagnoze().subscribe(
        (data)=>{
         // console.log(data);
         this.dataSource=new MatTableDataSource(data);
        }
      ),
      (error:Error)=>{
        console.log(error.name+' '+error.message)
      }
  }
}
