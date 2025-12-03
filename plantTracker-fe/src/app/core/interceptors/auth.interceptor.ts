// src/app/core/interceptors/auth.interceptor.ts
import { HttpInterceptorFn } from '@angular/common/http';
import { inject } from '@angular/core';
import { AuthService } from '../services/auth.service';
import { catchError, throwError } from 'rxjs';
import { Router } from '@angular/router';

export const authInterceptor: HttpInterceptorFn = (req, next) => {
  const authService = inject(AuthService);
  const router = inject(Router);
  
  // Ottieni il token
  const token = authService.getToken();

  // Se il token esiste e non è una richiesta di login/register, aggiungi l'header
  if (token && !req.url.includes('/auth/login') && !req.url.includes('/auth/register')) {
    req = req.clone({
      setHeaders: {
        Authorization: `Bearer ${token}`
      }
    });
  }

  // Gestisci le risposte e gli errori
  return next(req).pipe(
    catchError((error) => {
      // Se riceviamo 401 o 403, significa che il token non è valido
      if (error.status === 401 || error.status === 403) {
        console.warn('Token non valido o scaduto. Effettuo logout...');
        authService.logout();
        router.navigate(['/login']);
      }
      
      return throwError(() => error);
    })
  );
};