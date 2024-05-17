import { Component, Inject, OnInit } from '@angular/core';
import { MAT_DIALOG_DATA, MatDialogRef } from '@angular/material/dialog';
import { MatSnackBar } from '@angular/material/snack-bar';
import { Dijagnoza } from 'src/app/models/dijagnoza';
import { Odeljenje } from 'src/app/models/odeljenje';
import { Pacijent } from 'src/app/models/pacijent';
import { DijagnozaService } from 'src/app/services/dijagnoza.service';
import { OdeljenjeService } from 'src/app/services/odeljenje.service';
import { PacijentService } from 'src/app/services/pacijent.service';

@Component({
  selector: 'app-pacijent-dialog',
  templateUrl: './pacijent-dialog.component.html',
  styleUrls: ['./pacijent-dialog.component.css']
})
export class PacijentDialogComponent implements OnInit {
  flag!:number;
  odeljenja!:Odeljenje[];
  dijagnoze!:Dijagnoza[];

  constructor(
    public snackBar:MatSnackBar,
    public dialogRef:MatDialogRef<Pacijent>,
    @Inject(MAT_DIALOG_DATA) public data :Pacijent,
    public service:PacijentService,
    public odeljenjeService:OdeljenjeService,
    public dijagnozaService:DijagnozaService

  ){}
  ngOnInit(): void {
   this.dijagnozaService.getAllDijagnoze().subscribe(
    (data)=>{
      this.dijagnoze=data;
    }
   )
   this.odeljenjeService.getAllOdeljenja().subscribe(
    (data)=>{
      this.odeljenja=data;
    }
   )
  }

  public compareDijagnoza(a:Dijagnoza,b:Dijagnoza){
    return a.id==b.id;
  }

  public compareOdeljenje(a:Odeljenje,b:Odeljenje){
    return a.id==b.id;
  }

  public add(){
    this.service.addPacijent(this.data).subscribe(
      (data)=>{
        this.snackBar.open(`Uspesno dodat pacijent : ${this.data.ime} ${this.data.prezime}`,'U redu',{duration:2500})
      }
    ), (error:Error)=>{
      console.log(error.name+' '+error.message);
      this.snackBar.open('Neuspesno dodavanje','Zatvori',{duration:1500});
    }
  }

  public update(){
    this.service.updatePacijent(this.data).subscribe(
      (data)=>{
        this.snackBar.open(`Uspesno azuriran pacijent:  ${this.data.ime} ${this.data.prezime}`,`U redu`,{duration:2500})
      }
    ), (error:Error)=>{
      console.log(error.name+' '+error.message);
      this.snackBar.open(`Neuspesno azuriranje`,`Zatvori`,{duration:1500});
    }
  }
  
  public delete(){
    this.service.deletePacijent(this.data.id).subscribe(
      (data)=>{
        this.snackBar.open(` ${this.data.ime} ${this.data.prezime}`,'U redu',{duration:2500})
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

