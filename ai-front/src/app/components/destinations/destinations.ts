import { Component, inject, signal } from '@angular/core';
import { RouterLink } from '@angular/router';
import { catchError, of } from 'rxjs';
import { Api } from '../../services/api';
import { Destination } from '../../models/destination';
import { DESTINATIONS_FALLBACK } from '../../services/destinations.data';
import { RevealDirective } from '../../services/reveal.directive';

@Component({
  selector: 'app-destinations',
  standalone: true,
  imports: [RouterLink, RevealDirective],
  templateUrl: './destinations.html',
  styleUrl: './destinations.scss',
})
export class Destinations {
  private readonly api = inject(Api);
  protected readonly destinations = signal<Destination[]>([]);

  constructor() {
    this.api
      .getDestinations()
      .pipe(catchError(() => of(DESTINATIONS_FALLBACK)))
      .subscribe((list) => this.destinations.set(list));
  }

  protected formatPrice(value: number): string {
    return new Intl.NumberFormat('fr-FR').format(value);
  }
}
