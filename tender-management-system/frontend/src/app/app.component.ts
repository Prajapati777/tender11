import { Component, OnInit } from '@angular/core';
import { Router } from '@angular/router';
import { AuthService } from './core/services/auth.service';

@Component({
  selector: 'app-root',
  template: `
    <div class="app-container">
      <router-outlet></router-outlet>
    </div>
  `,
  styles: [`
    .app-container {
      width: 100%;
      height: 100vh;
    }
  `]
})
export class AppComponent implements OnInit {
  title = 'Tender Management System';

  constructor(
    private authService: AuthService,
    private router: Router
  ) {}

  ngOnInit() {
    // Check if user is logged in
    const token = localStorage.getItem('token');
    if (!token && !this.isPublicRoute()) {
      this.router.navigate(['/auth/login']);
    }
  }

  private isPublicRoute(): boolean {
    return this.router.url.includes('/auth');
  }
}
