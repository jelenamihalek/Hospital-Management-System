import { NgModule } from '@angular/core';
import { RouterModule, Routes } from '@angular/router';
import { BolnicaComponent } from './components/main/bolnica/bolnica.component';
import { OdeljenjeComponent } from './components/main/odeljenje/odeljenje.component';
import { DijagnozaComponent } from './components/main/dijagnoza/dijagnoza.component';
import { PacijentComponent } from './components/main/pacijent/pacijent.component';
import { HomeComponent } from './components/utility/home/home.component';
import { AutorComponent } from './components/utility/autor/autor.component';
import { AboutComponent } from './components/utility/about/about.component';

const routes: Routes = [
  {path:'bolnica',component:BolnicaComponent},
  {path:'odeljenje',component:OdeljenjeComponent},
  {path:'dijagnoza',component:DijagnozaComponent},
  {path:'pacijent',component:PacijentComponent},
  {path:'home',component:HomeComponent},
  {path:'autor',component:AutorComponent},
  {path:'about',component:AboutComponent},
  {path:'',component:HomeComponent,pathMatch:'full'},
];

@NgModule({
  imports: [RouterModule.forRoot(routes)],
  exports: [RouterModule]
})
export class AppRoutingModule { }
