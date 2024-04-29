import { Component } from '@angular/core';
import { PacijentService } from 'src/app/services/pacijent.service';

@Component({
  selector: 'app-pacijent',
  templateUrl: './pacijent.component.html',
  styleUrls: ['./pacijent.component.css']
})
export class PacijentComponent {

  constructor(private service:PacijentService){}
  ngOnInit(): void {
    this.loadData();
  }
  public loadData(){
      this.service.getAllPacijenti().subscribe(
        (data)=>{
          console.log(data);
        }
      ),
      (error:Error)=>{
        console.log(error.name+' '+error.message)
      }
  }
}
