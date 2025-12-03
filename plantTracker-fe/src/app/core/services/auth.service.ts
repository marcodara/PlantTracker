// src/app/core/services/auth.service.ts
import { Injectable, PLATFORM_ID, Inject } from '@angular/core';
import { isPlatformBrowser } from '@angular/common';
import { HttpClient, HttpErrorResponse } from '@angular/common/http';
import { BehaviorSubject, Observable, throwError } from 'rxjs';
import { tap, catchError, map } from 'rxjs/operators';
import { Router } from '@angular/router';
import { environment } from '../../../enviroments/enviroments'
import { User } from '../models/user.model';
import { AuthResponse } from '../models/auth-response.model';
import { RegisterRequest } from '../models/register-request.model';
import { LoginRequest } from '../models/login-request.model';
import { ErrorResponse } from  '../models/error-response.model';

@Injectable({
  providedIn: 'root'
})
export class AuthService {
  private readonly API_URL = `${environment.apiUrl}/auth`;
  private readonly TOKEN_KEY = 'jwt_token';
  private readonly USER_KEY = 'current_user';

  // BehaviorSubject per tenere traccia dello stato di autenticazione
  private currentUserSubject: BehaviorSubject<User | null>;
  public currentUser$: Observable<User | null>;

  private isAuthenticatedSubject: BehaviorSubject<boolean>;
  public isAuthenticated$: Observable<boolean>;

  private isBrowser: boolean;

  constructor(
    private http: HttpClient,
    private router: Router,
    @Inject(PLATFORM_ID) platformId: Object
  ) {
    // Verifica se siamo nel browser
    this.isBrowser = isPlatformBrowser(platformId);

    // Inizializza con i dati dal localStorage (se presenti e se siamo nel browser)
    const storedUser = this.getUserFromStorage();
    this.currentUserSubject = new BehaviorSubject<User | null>(storedUser);
    this.currentUser$ = this.currentUserSubject.asObservable();

    this.isAuthenticatedSubject = new BehaviorSubject<boolean>(!!storedUser);
    this.isAuthenticated$ = this.isAuthenticatedSubject.asObservable();
  }

  /**
   * Registrazione nuovo utente
   */
  register(request: RegisterRequest): Observable<any> {
    return this.http.post(`${this.API_URL}/register`, request).pipe(
      catchError(this.handleError)
    );
  }

  /**
   * Login utente
   */
  login(request: LoginRequest): Observable<AuthResponse> {
    return this.http.post<AuthResponse>(`${this.API_URL}/login`, request).pipe(
      tap(response => {
        // Salva token e user info
        this.setSession(response);
        
        // Aggiorna gli Observable
        const user: User = {
          id: response.id,
          nome: response.nome,
          email: response.email,
          ruolo: response.ruolo
        };
        this.currentUserSubject.next(user);
        this.isAuthenticatedSubject.next(true);
      }),
      catchError(this.handleError)
    );
  }

  /**
   * Logout utente
   */
  logout(): void {
    // Rimuovi dati dal localStorage solo se siamo nel browser
    if (this.isBrowser) {
      localStorage.removeItem(this.TOKEN_KEY);
      localStorage.removeItem(this.USER_KEY);
    }

    // Aggiorna gli Observable
    this.currentUserSubject.next(null);
    this.isAuthenticatedSubject.next(false);

    // Redirect al login
    this.router.navigate(['/login']);
  }

  /**
   * Verifica se l'utente è autenticato
   */
  isLoggedIn(): boolean {
    return !!this.getToken();
  }

  /**
   * Ottieni il token JWT
   */
  getToken(): string | null {
    if (!this.isBrowser) {
      return null;
    }
    return localStorage.getItem(this.TOKEN_KEY);
  }

  /**
   * Ottieni l'utente corrente
   */
  getCurrentUser(): User | null {
    return this.currentUserSubject.value;
  }

  /**
   * Valida token con il backend
   */
  validateToken(): Observable<boolean> {
    return this.http.get<{valid: boolean}>(`${this.API_URL}/validate`).pipe(
      map(response => response.valid),
      catchError(() => {
        this.logout();
        return throwError(() => new Error('Token non valido'));
      })
    );
  }

  /**
   * Salva la sessione (token e user info)
   */
  private setSession(authResponse: AuthResponse): void {
    if (!this.isBrowser) {
      return;
    }

    localStorage.setItem(this.TOKEN_KEY, authResponse.token);
    
    const user: User = {
      id: authResponse.id,
      nome: authResponse.nome,
      email: authResponse.email,
      ruolo: authResponse.ruolo
    };
    localStorage.setItem(this.USER_KEY, JSON.stringify(user));
  }

  /**
   * Recupera user info dal localStorage
   */
  private getUserFromStorage(): User | null {
    // Se non siamo nel browser, ritorna null
    if (!this.isBrowser) {
      return null;
    }

    const userJson = localStorage.getItem(this.USER_KEY);
    if (userJson) {
      try {
        return JSON.parse(userJson);
      } catch (e) {
        return null;
      }
    }
    return null;
  }

  /**
   * Gestione errori HTTP
   */
  private handleError(error: HttpErrorResponse): Observable<never> {
    let errorMessage = 'Si è verificato un errore';

    if (error.error instanceof ErrorEvent) {
      // Errore client-side
      errorMessage = `Errore: ${error.error.message}`;
    } else {
      // Errore server-side
      if (error.error?.error) {
        errorMessage = error.error.error;
      } else if (error.error?.message) {
        errorMessage = error.error.message;
      } else {
        errorMessage = `Codice errore: ${error.status}\nMessaggio: ${error.message}`;
      }
    }

    console.error('Errore HTTP:', errorMessage);
    return throwError(() => new Error(errorMessage));
  }

  /**
   * Verifica se l'utente ha un determinato ruolo
   */
  hasRole(role: string): boolean {
    const user = this.getCurrentUser();
    return user?.ruolo === role;
  }

  /**
   * Verifica se l'utente è admin
   */
  isAdmin(): boolean {
    return this.hasRole('ROLE_ADMIN');
  }
}