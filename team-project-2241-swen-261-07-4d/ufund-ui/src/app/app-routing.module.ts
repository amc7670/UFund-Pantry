import { NgModule } from '@angular/core';
import { RouterModule, Routes } from '@angular/router';
import {LoginComponent} from "./login/login.component";
import {NeedsComponent} from "./needs/needs.component";
import {AddComponent} from "./add/add.component";
import {BasketComponent} from "./basket/basket.component";

const routes: Routes = [
  {path : 'login', component: LoginComponent},
  {path : 'showNeeds' , component : NeedsComponent},
  {path : 'add' , component : AddComponent},
  {path : 'basket' , component : BasketComponent},
  {path : '', redirectTo : 'login', pathMatch : "full"}

];

@NgModule({
  imports: [RouterModule.forRoot(routes)],
  exports: [RouterModule]
})
export class AppRoutingModule { }
