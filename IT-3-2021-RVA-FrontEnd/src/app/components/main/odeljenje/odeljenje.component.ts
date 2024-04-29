import { Component, OnDestroy, OnInit } from '@angular/core';
import { MatTableDataSource } from '@angular/material/table';
import { Subscription } from 'rxjs';
import { Odeljenje } from 'src/app/models/odeljenje';
import { OdeljenjeService } from 'src/app/services/odeljenje.service';

@Component({
  selector: 'app-odeljenje',
  templateUrl: './odeljenje.component.html',
  styleUrls: ['./odeljenje.component.css']
})
export class OdeljenjeComponent implements OnInit,OnDestroy {

  displayedColumns=['id','naziv','lokacija','oznaka','bolnica','actions'];
  dataSource!:MatTableDataSource<Odeljenje>;
  subscription!:Subscription;
  constructor(private service:OdeljenjeService){}
  ngOnDestroy(): void {
    this.subscription.unsubscribe();
  }
  ngOnInit(): void {
    this.loadData();
  }
  public loadData(){
      this.subscription=this.service.getAllOdeljenja().subscribe(
        (data)=>{
        
         this.dataSource=new MatTableDataSource(data);
        }
      ),
      (error:Error)=>{
        console.log(error.name+' '+error.message)
      }
  }
}
