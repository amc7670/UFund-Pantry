import { Component, OnInit } from '@angular/core';

import { Need } from '../need';
import { NeedService } from '../need.service';
import {debounceTime, distinctUntilChanged, switchMap} from "rxjs/operators";
import {Subject} from "rxjs";
import { User, AuthService } from '../auth.service';
import { Router } from '@angular/router';
import { BasketService } from '../basket.service';


@Component({
  selector: 'app-needs',
  templateUrl: './needs.component.html',
  styleUrl: './needs.component.css'
})

export class NeedsComponent implements OnInit{
  selectedNeed?: Need;

  user: User;
  needs: Need[] = []
  private searchTerm = new Subject<string>()

  constructor(
    private needService: NeedService,
    private router: Router,
    private basketService: BasketService,
    private authService: AuthService,
  ){
    this.user = this.authService.getUser();
  }

  ngOnInit(): void{
    this.getNeeds();
    this.searchTerm.pipe(
      debounceTime(300),
      distinctUntilChanged(),
      switchMap((term: string) => this.needService.searchNeeds(term)))
      .subscribe((needs) => this.needs = needs);
  }

  /**
   * Shows the need when clicked
   * @param need The selected need
   */
  onSelect(need: Need): void {
    this.selectedNeed = need;
  }

  /**
   * Gets the list of needs
   */
  getNeeds(): void {
    this.needService.getNeeds().subscribe(
      (needs) => this.needs = needs
    )
  }

  /**
   * Clears the search by showing the whole needs page
   */
  clearSearch() {
    this.getNeeds();
  }

  /**
   * Searches the need based on the term typed in
   * @param term What the user searched for
   */
  search(term:string):void{
    this.searchTerm.next(term);
  }

  /**
   * Deletes the need from the cupboard
   * @param need The need to be deleted
   */
  delete(need: Need): void {
    this.needs = this.needs.filter(n => n !== need);
    this.needService.deleteNeed(need.id).subscribe();
  }

  /**
   * Routes to the page to add a need
   */
  add(){
    this.router.navigate(['/add'])
  }

  /**
   * Routes to the basket page
   */
  basket(){
  this.router.navigate(['/basket'])
  }

  /**
   * Routes back to the login page
   */
  logout() {
  this.router.navigate(['/login'])
  }

  /**
   * Adds the selected need to the users basket
   * @param need The need to be added
   */
  addToBasket(need : Need){
    this.basketService.addToBasket(need)
      .subscribe(need => {
        this.router.navigate(['basket'])
      });
  }

  }

