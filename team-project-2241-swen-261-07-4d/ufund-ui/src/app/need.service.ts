import { Injectable } from '@angular/core';
import {HttpClient,HttpHeaders} from "@angular/common/http";
import { catchError, map, tap } from 'rxjs/operators';
import {Observable, of} from "rxjs";
import {Need} from "./need";
import { MessageService } from './message.service';

@Injectable({
  providedIn: 'root'
})

export class NeedService {
  private needURL = '/needs'

  httpOptions = {
    headers: new HttpHeaders({ 'Content-Type': 'application/json' })
  };

  constructor(private http:HttpClient, private messageService: MessageService) {}

  /**
   * Gets the list of needs
   */
  getNeeds(): Observable<Need[]>{
      return this.http.get<Need[]>(this.needURL);
  }

  /**
   * Gets on need via ID
   * @param id The needs iD
   */
  getNeed(id:number): Observable<Need> {
    const url = `${this.needURL}/${id}`;

    return this.http.get<Need>(url, this.httpOptions).pipe(
      tap(_ => this.log(`got need id=${id}`)),
      catchError(this.handleError<Need>('getNeed'))
    );
  }

  /**
   * Searches the needs list
   * @param term
   */
  searchNeeds(term:string): Observable<Need[]> {
    if(!term.trim()){
      return of([]);
    }
    return this.http.get<Need[]>(`${this.needURL}/?name=${term}`);
  }

  /**
   * Adds a need to the cupboard
   * @param need The need to be added
   */
  addNeed(need: Need): Observable<Need> {
    return this.http.post<Need>(this.needURL, need, this.httpOptions).pipe(
      tap((newNeed: Need) => this.log(`added need w/ id=${newNeed.id}`)),
      catchError(this.handleError<Need>('addNeed'))
    );
  }

  /**
   * Deletes a need from the cupboard
   * @param id The ID of the need to be deleted
   */
  deleteNeed(id: number): Observable<Need> {
    const url = `${this.needURL}/${id}`;

    return this.http.delete<Need>(url, this.httpOptions).pipe(
      tap(_ => this.log(`deleted need id=${id}`)),
      catchError(this.handleError<Need>('deleteNeed'))
    );
  }

  private log(message: string) {
    this.messageService.add(`NeedService: ${message}`);
  }

  private handleError<T>(operation = 'operation', result?: T) {
    return (error: any): Observable<T> => {

      console.error(error);

      this.log(`${operation} failed: ${error.message}`);

      return of(result as T);
    };
  }

  /**
   * Updates a need
   * @param need The need to be updated
   */
  updateNeed(need: Need): Observable<any> {
    return this.http.put(this.needURL, need, this.httpOptions);
  }
}
