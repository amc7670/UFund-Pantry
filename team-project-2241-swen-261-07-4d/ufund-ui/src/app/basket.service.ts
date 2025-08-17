import {HttpClient, HttpHeaders} from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Need } from './need';
import {catchError, map, Observable, of, tap} from 'rxjs';
import { MessageService } from './message.service';

interface ServerResponse {
  readonly message: string;
}

@Injectable({
  providedIn: 'root'
})
export class BasketService {
  private fundURL = '/funding'

  httpOptions = {
    headers: new HttpHeaders({ 'Content-Type': 'application/json' }),
  };
  constructor(private http: HttpClient, private messageService: MessageService) { }

  /**
   * Adds a need to the basket
   * @param need The need to be added
   */
  addToBasket(need: Need): Observable<boolean>{
    return this.http.put<ServerResponse>(this.fundURL, need, this.httpOptions).pipe(
        tap((isSuccessful: ServerResponse) => this.log(`added need w/ id=${need.id}`)),
        map((isSuccessful: ServerResponse) => isSuccessful.message === "Success"),
        catchError(this.handleError<boolean>('addToBasket'))
      );
  }

  /**
   * Deletes a need from the basket
   * @param need The need to be removed
   */
  remFromBasket(need : Need){
    return this.http.delete<ServerResponse>(`${this.fundURL}/${need.id}`, this.httpOptions).pipe(
      tap((isSuccessful: ServerResponse) => this.log(`removed need w/ id=${need.id}`)),
      map((isSuccessful: ServerResponse) => isSuccessful.message === "Success"),
      catchError(this.handleError<boolean>('remFromBasket'))
    );
  }

  /**
   * Gets the users basket
   */
  getBasket(): Observable<Need[]>{
    return this.http.get<Need[]>(this.fundURL);
  }

  /**
   * Gets the users previous basket
   */
  getPrevBasket(): Observable<string[]>{
    return this.http.get<string[]>(this.fundURL+"/prevBasket");
  }

  /**
   * Checkouts the current basket
   */
  checkout() {
    return this.http.delete<ServerResponse>(this.fundURL+"/checkout");
  }

  private log(message: string) {
    this.messageService.add(`BasketService: ${message}`);
  }

  private handleError<T>(operation = 'operation', result?: T) {
    return (error: any): Observable<T> => {

      console.error(error);

      this.log(`${operation} failed: ${error.message}`);

      return of(result as T);
    };
  }
}