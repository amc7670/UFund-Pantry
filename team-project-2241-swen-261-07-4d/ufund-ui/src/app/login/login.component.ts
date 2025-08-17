import { Component } from '@angular/core';
import { AuthService } from '../auth.service';
import { Router } from '@angular/router';
import { User } from '../auth.service';

@Component({
  selector: 'app-login',
  templateUrl: './login.component.html',
  styleUrls: ['./login.component.css'] // Corrected from styleUrl to styleUrls
})
export class LoginComponent {
  //The users credentials
  credentials = { username: '' };

  constructor(private authService: AuthService, private router: Router) {}

  /**
   * Logins the user from the username
   */
  login() {
    this.authService.login(this.credentials.username).subscribe({
      next: this.handleUpdateResponse.bind(this),
      error: this.handleError.bind(this)
    });
  }

  /**
   * Routes the user to the needs list
   * @param user The user that is login
   */
  private handleUpdateResponse(user: User) {
    console.log('Login successful', user);
    this.router.navigate(['showNeeds']);
  }

  /**
   * The error handler for login
   * @param error Any error that occurs
   */
  private handleError(error: any) {
    //console.log('Login successful', user);
    this.router.navigate(['showNeeds']);
    console.error('Login failed', error);
  }

}
