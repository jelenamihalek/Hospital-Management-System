import { Component, OnDestroy, OnInit } from '@angular/core';
import { MatDialog } from '@angular/material/dialog';
import { MatTableDataSource } from '@angular/material/table';
import { Subscription } from 'rxjs';
import { Dijagnoza } from 'src/app/models/dijagnoza';
import { Odeljenje } from 'src/app/models/odeljenje';
import { Pacijent } from 'src/app/models/pacijent';
import { PacijentService } from 'src/app/services/pacijent.service';
import { PacijentDialogComponent } from '../../dialogs/pacijent-dialog/pacijent-dialog.component';

@Component({
  selector: 'app-pacijent',
  templateUrl: './pacijent.component.html',
  styleUrls: ['./pacijent.component.css']
})
export class PacijentComponent implements OnInit,OnDestroy {
  //niz stringova putem koga se predstavljaju kolona tabele
    displayedColumns=['id','ime','prezime','zdrOsiguranje','datumRodjenja','odeljenje','dijagnoza','actions'];
    dataSource!:MatTableDataSource<Pacijent>;
    subscription!:Subscription;
    constructor(private service:PacijentService,
      public dialog:MatDialog
    ){}
    ngOnDestroy(): void {
      this.subscription.unsubscribe();
    }
    ngOnInit(): void {
      this.loadData();
    }
    public loadData(){
        this.subscription=this.service.getAllPacijenti().subscribe(
          (data)=>{
          
           this.dataSource=new MatTableDataSource(data);
          }
        ),
        (error:Error)=>{
          console.log(error.name+' '+error.message)
        }
    }
  
    public openDialog(flag:number,id?:number,ime?:string,prezime?:string,zdrOsiguranje?:boolean,datumRodjenja?:Date,odeljenje?:Odeljenje,dijagnoza?:Dijagnoza){
      const dialogRef=this.dialog.open(PacijentDialogComponent,{data:{id,ime,prezime,zdrOsiguranje,datumRodjenja,odeljenje,dijagnoza}});
      dialogRef.componentInstance.flag=flag;
      dialogRef.afterClosed().subscribe(
      (result)=>{
        if(result==1){
          this.loadData();
        }
      }
      );
  }
  }
  
