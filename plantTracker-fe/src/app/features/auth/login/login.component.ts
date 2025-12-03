// src/app/features/auth/login/login.component.ts
import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormBuilder, FormGroup, Validators, ReactiveFormsModule } from '@angular/forms';
import { Router, RouterModule, ActivatedRoute } from '@angular/router';
import { AuthService } from '../../../core/services/auth.service';

// PrimeNG Imports
import { CardModule } from 'primeng/card';
import { InputTextModule } from 'primeng/inputtext';
import { PasswordModule } from 'primeng/password';
import { ButtonModule } from 'primeng/button';
import { MessageModule } from 'primeng/message';
import { MessagesModule } from 'primeng/messages';
import { ToastModule } from 'primeng/toast';
import { MessageService } from 'primeng/api';

@Component({
  selector: 'app-login',
  standalone: true,
  imports: [
    CommonModule,
    ReactiveFormsModule,
    RouterModule,
    CardModule,
    InputTextModule,
    PasswordModule,
    ButtonModule,
    MessageModule,
    MessagesModule,
    ToastModule,
],
  providers: [MessageService],
  templateUrl: './login.component.html',
  styleUrl: './login.component.css'
})
export class LoginComponent implements OnInit {
  loginForm!: FormGroup;
  loading = false;
  errorMessage = '';
  returnUrl: string = '/dashboard';

  constructor(
    private fb: FormBuilder,
    private authService: AuthService,
    private router: Router,
    private route: ActivatedRoute,
    private messageService: MessageService
  ) {}

  ngOnInit(): void {
    // Se già loggato, redirect alla dashboard
    if (this.authService.isLoggedIn()) {
      this.router.navigate(['/dashboard']);
      return;
    }

    // Recupera l'URL di ritorno (se presente)
    this.returnUrl = this.route.snapshot.queryParams['returnUrl'] || '/dashboard';

    // Inizializza il form
    this.loginForm = this.fb.group({
      email: ['', [Validators.required, Validators.email]],
      password: ['', [Validators.required, Validators.minLength(6)]]
    });
  }

  // Getter per accedere facilmente ai controlli del form
  get email() {
    return this.loginForm.get('email');
  }

  get password() {
    return this.loginForm.get('password');
  }

  onSubmit(): void {
    // Reset messaggi errore
    this.errorMessage = '';

    // Valida il form
    if (this.loginForm.invalid) {
      this.markFormGroupTouched(this.loginForm);
      this.showError('Compila tutti i campi correttamente');
      return;
    }

    this.loading = true;
    const credentials = this.loginForm.value;

    this.authService.login(credentials).subscribe({
      next: (response) => {
        console.log('Login effettuato con successo:', response);
        
        this.showSuccess(`Benvenuto ${response.nome}!`);
        
        // Redirect dopo un breve delay per mostrare il messaggio
        setTimeout(() => {
          this.router.navigate(['/dashboard']);
        }, 1000);
      },
      error: (error) => {
        console.error('Errore durante il login:', error);
        this.loading = false;
        this.errorMessage = error.message || 'Credenziali non valide';
        this.showError(this.errorMessage);
      },
      complete: () => {
        this.loading = false;
      }
    });
  }

  // Marca tutti i campi come "touched" per mostrare gli errori
  private markFormGroupTouched(formGroup: FormGroup): void {
    Object.keys(formGroup.controls).forEach(key => {
      const control = formGroup.get(key);
      control?.markAsTouched();
    });
  }

  // Mostra messaggio di successo
  private showSuccess(message: string): void {
    this.messageService.add({
      severity: 'success',
      summary: 'Successo',
      detail: message,
      life: 3000
    });
  }

  // Mostra messaggio di errore
  private showError(message: string): void {
    this.messageService.add({
      severity: 'error',
      summary: 'Errore',
      detail: message,
      life: 5000
    });
  }

  // Metodi helper per la validazione nel template
  isFieldInvalid(fieldName: string): boolean {
    const field = this.loginForm.get(fieldName);
    return !!(field && field.invalid && (field.dirty || field.touched));
  }

  getErrorMessage(fieldName: string): string {
    const field = this.loginForm.get(fieldName);
    
    if (field?.hasError('required')) {
      return 'Campo obbligatorio';
    }
    
    if (field?.hasError('email')) {
      return 'Email non valida';
    }
    
    if (field?.hasError('minlength')) {
      const minLength = field.errors?.['minlength'].requiredLength;
      return `Minimo ${minLength} caratteri`;
    }
    
    return '';
  }
}