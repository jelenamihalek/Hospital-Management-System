import { Component, Inject } from '@angular/core';
import { MAT_DIALOG_DATA, MatDialogRef } from '@angular/material/dialog';
import { MatSnackBar } from '@angular/material/snack-bar';
import { Dijagnoza } from 'src/app/models/dijagnoza';
import { DijagnozaService } from 'src/app/services/dijagnoza.service';

@Component({
  selector: 'app-dijagnoza-dialog',
  templateUrl: './dijagnoza-dialog.component.html',
  styleUrls: ['./dijagnoza-dialog.component.css']
})
export class DijagnozaDialogComponent {

  flag!:number;
  constructor(
    public snackBar:MatSnackBar,
    public dialogRef:MatDialogRef<Dijagnoza>,
    @Inject(MAT_DIALOG_DATA) public data :Dijagnoza,
    public service:DijagnozaService

  ){}

  public add(){
    this.service.addDijagnoza(this.data).subscribe(
      (data)=>{
        this.snackBar.open(`Uspesno dodata dijagnoza sa nazivom: ${this.data.naziv}`,'U redu',{duration:2500})
      }
    ), (error:Error)=>{
      console.log(error.name+' '+error.message);
      this.snackBar.open('Neuspesno dodavanje','Zatvori',{duration:1500});
    }
  }

  public update(){
    this.service.updateDijagnoza(this.data).subscribe(
      (data)=>{
        this.snackBar.open(`Uspesno azurirana dijagnoza sa nazivom: ${data.naziv}`,`U redu`,{duration:2500})
      }
    ), (error:Error)=>{
      console.log(error.name+' '+error.message);
      this.snackBar.open(`Neuspesno azuriranje`,`Zatvori`,{duration:1500});
    }
  }
  
  public delete(){
    this.service.deleteDijagnoza(this.data.id).subscribe(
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
