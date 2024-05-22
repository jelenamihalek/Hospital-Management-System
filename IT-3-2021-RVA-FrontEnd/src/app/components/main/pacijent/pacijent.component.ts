import { Component, Input, OnChanges, OnDestroy, OnInit, SimpleChanges, ViewChild } from '@angular/core';
import { MatDialog } from '@angular/material/dialog';
import { MatTableDataSource } from '@angular/material/table';
import { Subscription } from 'rxjs';
import { Dijagnoza } from 'src/app/models/dijagnoza';
import { Odeljenje } from 'src/app/models/odeljenje';
import { Pacijent } from 'src/app/models/pacijent';
import { PacijentService } from 'src/app/services/pacijent.service';
import { PacijentDialogComponent } from '../../dialogs/pacijent-dialog/pacijent-dialog.component';
import { MatPaginator } from '@angular/material/paginator';
import { MatSort } from '@angular/material/sort';

@Component({
  selector: 'app-pacijent',
  templateUrl: './pacijent.component.html',
  styleUrls: ['./pacijent.component.css']
})
export class PacijentComponent implements OnInit,OnDestroy, OnChanges {
  //niz stringova putem koga se predstavljaju kolona tabele
    displayedColumns=['id','ime','prezime','zdrOsiguranje','datumRodjenja','odeljenje','actions'];
    dataSource!:MatTableDataSource<Pacijent>;
    subscription!:Subscription;

    @ViewChild(MatSort,{static:false}) sort!:MatSort;
    @ViewChild(MatPaginator,{static:false}) paginator!:MatPaginator;
    
    @Input()
    childSelectedDijagnoza!:Dijagnoza;

    constructor(private service:PacijentService,
      public dialog:MatDialog
    ){}
    ngOnChanges(changes: SimpleChanges): void {
      this.loadData();
    }
    ngOnDestroy(): void {
      this.subscription.unsubscribe();
    }
    ngOnInit(): void {
      this.loadData();
    }
    public loadData(){

        this.subscription=this.service.getAllPacijentiByDijagnoza(this.childSelectedDijagnoza.id).subscribe(
          
          (data)=>{
           this.dataSource=new MatTableDataSource(data);
           this.dataSource.sort=this.sort;
           this.dataSource.paginator=this.paginator;
          }   
    
        ),
        (error:Error)=>{
          console.log(error.name+' '+error.message)
        }
    }
  
    public openDialog(flag:number,id?:number,ime?:string,prezime?:string,zdrOsiguranje?:boolean,datumRodjenja?:Date,odeljenje?:Odeljenje){
      const dialogRef=this.dialog.open(PacijentDialogComponent,{data:{id,ime,prezime,zdrOsiguranje,datumRodjenja,odeljenje}});
      dialogRef.componentInstance.flag=flag;
      dialogRef.componentInstance.data.dijagnoza = this.childSelectedDijagnoza;
      dialogRef.afterClosed().subscribe(
      (result)=>{
        if(result==1){
          this.loadData();
        }
      }
      );
  }

  public applyFilter(filter:any){
    filter=filter.target.value;
    filter=filter.trim();
    filter=filter.toLocaleLowerCase();
    this.dataSource.filter=filter;
  }
  }
  
