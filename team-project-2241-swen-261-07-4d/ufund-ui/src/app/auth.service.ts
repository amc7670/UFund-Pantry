import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { map, Observable, tap } from 'rxjs';

interface RoleResponse {
  name: string;
  permissions: string[];
}

interface LoginResponse {
  username: string;
}

export class User {
  constructor(
    readonly username: string,
  ) {}

  /**
   * Checks if the user is an admin
   */
  isAdmin(): boolean {
    return this.username === "admin";
  }
}

@Injectable({
  providedIn: 'root'
})
export class AuthService {
  private loginURL = '/login';
  private user: User | null = null;

  constructor(private http: HttpClient) {}

  /**
   * Logs the user in
   * @param username The users username
   */
  login(username: string): Observable<User> {
    return this.http.post<LoginResponse>(this.loginURL, username, {withCredentials: true})
      .pipe(
        map(response => {
          return new User(response.username);
        }),
        tap(user => this.user = user)
      );
  }

  getUser(): User {
    return this.user!;
  }
}

