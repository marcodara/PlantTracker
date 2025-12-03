// src/app/core/guards/auth.guard.ts
import { CanActivateFn, Router } from '@angular/router';
import { inject } from '@angular/core';
import { AuthService } from '../services/auth.service';

export const authGuard: CanActivateFn = (route, state) => {
  const authService = inject(AuthService);
  const router = inject(Router);

  // Verifica se l'utente è autenticato
  if (authService.isLoggedIn()) {
    return true;
  }

  // Se non è autenticato, salva l'URL richiesto e reindirizza al login
  console.warn('Accesso negato. Redirigo al login...');
  router.navigate(['/login'], { 
    queryParams: { returnUrl: state.url } 
  });
  
  return false;
};