import { Component, Inject, OnInit } from '@angular/core';
import { MAT_DIALOG_DATA, MatDialogRef } from '@angular/material/dialog';
import { MatSnackBar } from '@angular/material/snack-bar';
import { Bolnica } from 'src/app/models/bolnica';
import { Odeljenje } from 'src/app/models/odeljenje';
import { BolnicaService } from 'src/app/services/bolnica.service';
import { OdeljenjeService } from 'src/app/services/odeljenje.service';

@Component({
  selector: 'app-odeljenje-dialog',
  templateUrl: './odeljenje-dialog.component.html',
  styleUrls: ['./odeljenje-dialog.component.css']
})
export class OdeljenjeDialogComponent implements OnInit {
  flag!:number;
  bolnice!:Bolnica[];
//bolnica!:Bolnica;

  constructor(
    public snackBar:MatSnackBar,
    public dialogRef:MatDialogRef<Odeljenje>,
    @Inject(MAT_DIALOG_DATA) public data :Odeljenje,
    public service:OdeljenjeService,
    public bolnicaService:BolnicaService,

  ){}
  ngOnInit(): void {
   this.bolnicaService.getAllBolnice().subscribe(
    (data)=>{
      this.bolnice=data;
    }
   )
  }

  public compare(a:Bolnica,b:Bolnica){
    return a.id==b.id;
  }

  public add(){
    this.service.addOdeljenje(this.data).subscribe(
      (data)=>{
        this.snackBar.open(`Uspesno dodato odeljenje sa nazivom: ${this.data.naziv}`,'U redu',{duration:2500})
      }
    ), (error:Error)=>{
      console.log(error.name+' '+error.message);
      this.snackBar.open('Neuspesno dodavanje','Zatvori',{duration:1500});
    }
  }

  public update(){
    this.service.updateOdeljenje(this.data).subscribe(
      (data)=>{
        this.snackBar.open(`Uspesno azurirano odeljenje sa nazivom: ${data.naziv}`,`U redu`,{duration:2500})
      }
    ), (error:Error)=>{
      console.log(error.name+' '+error.message);
      this.snackBar.open(`Neuspesno azuriranje`,`Zatvori`,{duration:1500});
    }
  }
  
  public delete(){
    this.service.deleteOdeljenje(this.data.id).subscribe(
      (data)=>{
        this.snackBar.open(`${data.naziv}`,'U redu',{duration:2500})
      }
    ), (error:Error)=>{
      console.log(error.name+' '+error.message);
      this.snackBar.open(`Neuspesno dodavanje`,`Zatvori`,{duration:1500});
    }
  }

  public cancel(){
    this.dialogRef.close();
    this.snackBar.open(`Odustali ste od izmena`,`Zatvori`,{duration:1500});
  }

  
}
