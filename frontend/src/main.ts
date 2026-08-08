import { bootstrapApplication } from '@angular/platform-browser';
import { provideHttpClient, HttpClient } from '@angular/common/http';
import { Component, inject } from '@angular/core';
import { FormBuilder, ReactiveFormsModule, Validators } from '@angular/forms';
import { CommonModule } from '@angular/common';

interface RegistrationResponse { id: number; paymentStatus: string; }

@Component({
  selector: 'app-root', standalone: true, imports: [CommonModule, ReactiveFormsModule],
  template: `
  <main class="page"><section class="hero"><p class="eyebrow">Música clásica</p><h1>Registro para eventos musicales</h1><p>Registre sus datos para asistir al evento.</p></section>
  <section class="card"><form [formGroup]="form" (ngSubmit)="submit()">
    <label>Nombre<input formControlName="nombre" placeholder="Ej. Ana"></label>
    <label>Apellido<input formControlName="apellido" placeholder="Ej. García"></label>
    <label>Número de documento<input formControlName="numeroDocumento" placeholder="Ej. 12345678"></label>
    <button type="submit" [disabled]="form.invalid || loading">{{loading ? 'Registrando...' : 'Registrarme'}}</button>
  </form><p class="success" *ngIf="response">Registro #{{response.id}} creado. Estado de pago: <strong>{{response.paymentStatus}}</strong></p><p class="error" *ngIf="error">{{error}}</p></section></main>`
})
export class AppComponent {
  private fb = inject(FormBuilder); private http = inject(HttpClient);
  loading = false; response?: RegistrationResponse; error = '';
  form = this.fb.nonNullable.group({nombre: ['', Validators.required], apellido: ['', Validators.required], numeroDocumento: ['', Validators.required]});
  submit(): void { if (this.form.invalid) return; this.loading = true; this.error = ''; this.response = undefined;
    this.http.post<RegistrationResponse>('http://localhost:8080/api/registrations', this.form.getRawValue()).subscribe({next: r => {this.response = r; this.form.reset(); this.loading = false;}, error: () => {this.error = 'No se pudo completar el registro.'; this.loading = false;}});
  }
}
bootstrapApplication(AppComponent, {providers: [provideHttpClient()]}).catch(console.error);
