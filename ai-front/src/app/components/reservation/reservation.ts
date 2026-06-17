import { Component, inject, signal } from '@angular/core';
import {
  FormBuilder,
  ReactiveFormsModule,
  Validators,
} from '@angular/forms';
import { catchError, of } from 'rxjs';
import { Api } from '../../services/api';
import {
  Destination,
  ReservationResponse,
} from '../../models/destination';
import { DESTINATIONS_FALLBACK } from '../../services/destinations.data';
import { RevealDirective } from '../../services/reveal.directive';

@Component({
  selector: 'app-reservation',
  standalone: true,
  imports: [ReactiveFormsModule, RevealDirective],
  templateUrl: './reservation.html',
  styleUrl: './reservation.scss',
})
export class Reservation {
  private readonly api = inject(Api);
  private readonly fb = inject(FormBuilder);

  protected readonly destinations = signal<Destination[]>([]);
  protected readonly confirmation = signal<ReservationResponse | null>(null);
  protected readonly submitting = signal(false);
  protected readonly serverError = signal<string | null>(null);
  protected readonly today = new Date().toISOString().split('T')[0];

  protected readonly form = this.fb.nonNullable.group({
    fullName: ['', [Validators.required, Validators.minLength(2)]],
    email: ['', [Validators.required, Validators.email]],
    destinationId: ['', Validators.required],
    departureDate: ['', Validators.required],
    travelers: [1, [Validators.required, Validators.min(1), Validators.max(8)]],
  });

  constructor() {
    this.api
      .getDestinations()
      .pipe(catchError(() => of(DESTINATIONS_FALLBACK)))
      .subscribe((list) => this.destinations.set(list));
  }

  protected control(name: keyof typeof this.form.controls) {
    return this.form.controls[name];
  }

  submit(): void {
    this.serverError.set(null);
    if (this.form.invalid) {
      this.form.markAllAsTouched();
      return;
    }

    this.submitting.set(true);
    this.api.reserve(this.form.getRawValue()).subscribe({
      next: (res) => {
        this.confirmation.set(res);
        this.submitting.set(false);
      },
      error: () => {
        this.serverError.set(
          'Impossible de joindre le moteur de reservation. Verifiez que le backend est demarre.',
        );
        this.submitting.set(false);
      },
    });
  }

  reset(): void {
    this.confirmation.set(null);
    this.form.reset({ travelers: 1, destinationId: '', departureDate: '', fullName: '', email: '' });
  }
}
