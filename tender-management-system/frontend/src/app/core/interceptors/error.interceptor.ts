import { Injectable } from '@angular/core';
import { HttpInterceptor, HttpRequest, HttpHandler, HttpEvent, HttpErrorResponse } from '@angular/common/http';
import { Observable, throwError } from 'rxjs';
import { catchError } from 'rxjs/operators';
import { ToastrService } from 'ngx-toastr';
import { Router } from '@angular/router';

@Injectable()
export class ErrorInterceptor implements HttpInterceptor {
  constructor(
    private toastr: ToastrService,
    private router: Router
  ) {}

  intercept(
    request: HttpRequest<any>,
    next: HttpHandler
  ): Observable<HttpEvent<any>> {
    return next.handle(request).pipe(
      catchError((error: HttpErrorResponse) => {
        if (error.status === 401) {
          this.toastr.error('Unauthorized. Please login again.');
          this.router.navigate(['/auth/login']);
        } else if (error.status === 403) {
          this.toastr.error('Access denied.');
        } else if (error.status === 404) {
          this.toastr.error('Resource not found.');
        } else if (error.status >= 500) {
          this.toastr.error('Server error. Please try again later.');
        } else {
          this.toastr.error(error.error?.message || 'An error occurred');
        }
        return throwError(() => error);
      })
    );
  }
}
