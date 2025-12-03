// GUARD PER RUOLI SPECIFICI

import { CanActivateFn, Router } from '@angular/router';
import { inject } from '@angular/core';
import { AuthService } from '../services/auth.service';

export const roleGuard = (allowedRoles: string[]): CanActivateFn => {
  return (route, state) => {
    const authService = inject(AuthService);
    const router = inject(Router);

    if (!authService.isLoggedIn()) {
      router.navigate(['/login']);
      return false;
    }

    const user = authService.getCurrentUser();
    if (user && allowedRoles.includes(user.ruolo)) {
      return true;
    }

    console.warn('Accesso negato: ruolo insufficiente');
    router.navigate(['/dashboard']);
    return false;
  };
};

// Uso nelle routes:
// {
//   path: 'admin',
//   component: AdminComponent,
//   canActivate: [roleGuard(['ROLE_ADMIN'])]
// }
