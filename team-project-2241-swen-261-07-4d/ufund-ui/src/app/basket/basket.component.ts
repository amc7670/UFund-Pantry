import { Component } from '@angular/core';
import {Router} from "@angular/router";
import { Need } from '../need';
import { BasketService } from '../basket.service';
import { NeedService } from '../need.service';


@Component({
  selector: 'app-basket',
  templateUrl: './basket.component.html',
  styleUrl: './basket.component.css'
})
export class BasketComponent {
  basket: Need[] = []
  prevBasket: string[] = []
  need!: Need;

  constructor(private router: Router,
              private basketService: BasketService,
              private needService: NeedService){
  }

  ngOnInit(): void{
    this.getBasket();
    this.getPrevBasket();
  }

  /**
   * Gets the users basket
   */
  getBasket(): void {
    this.basketService.getBasket()
      .subscribe(
      (basket) => this.basket = basket
    )
  }

  /**
   * Gets the users previous basket
   */
  getPrevBasket(): void {
    this.basketService.getPrevBasket()
      .subscribe(
      (prevBasket) => this.prevBasket = prevBasket
    )
  }

  /**
   * Removes a need from the users basket
   * @param need The need to be removed
   */
    removeFromBasket(need:Need):void {
      this.basketService.remFromBasket(need)
        .subscribe(isSuccess => this.basket = this.basket.filter((n:Need) => n.id !== need.id));
    }

  /**
   * Gets the need via ID
   * @param id The needs iD
   */
    getNeed(id:number) {
      this.needService.getNeed(id).subscribe(
        (need) => need
      )
    }

  /**
   * Checkouts the current basket
   */
    checkout(){
      this.basketService.checkout().subscribe(()=>this.backToNeeds());
    }

  /**
   * Reroutes the user to the needs list
   */
    backToNeeds() {
      this.router.navigate(['showNeeds']);
    }
}