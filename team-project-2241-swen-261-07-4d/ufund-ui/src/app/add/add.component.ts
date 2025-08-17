import { Component, numberAttribute, OnInit } from '@angular/core';

import { Need } from '../need';
import { NeedService } from '../need.service';
import {Router} from "@angular/router";

@Component({
  selector: 'app-add',
  templateUrl: './add.component.html',
  styleUrl: './add.component.css'
})
export class AddComponent {

  constructor(private needService: NeedService,
              private rounter: Router) {
  }

  /**
   * This function adds a need to the cupboard
   * @param name The name of the need
   * @param cost The cost of the need
   * @param quantity The quantity of the need
   * @param type The type of the need
   */
  add(name: string, cost: number, quantity: number, type: string): void {
    name = name.trim();
    type = type.trim();
    if (!name) { return; }
    this.needService.addNeed({ name, cost, quantity, type } as unknown as Need)
      .subscribe(need => {
        this.rounter.navigate(['showNeeds'])
      });
  }


}
