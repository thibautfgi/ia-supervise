import { Component, inject, signal } from '@angular/core';
import { ActivatedRoute, RouterLink } from '@angular/router';
import { catchError, of, switchMap } from 'rxjs';
import { Api } from '../../services/api';
import { Destination } from '../../models/destination';
import { DESTINATIONS_FALLBACK } from '../../services/destinations.data';
import { RevealDirective } from '../../services/reveal.directive';

@Component({
  selector: 'app-destination-detail',
  standalone: true,
  imports: [RouterLink, RevealDirective],
  templateUrl: './destination-detail.html',
  styleUrl: './destination-detail.scss',
})
export class DestinationDetail {
  private readonly route = inject(ActivatedRoute);
  private readonly api = inject(Api);

  protected readonly destination = signal<Destination | null>(null);
  protected readonly notFound = signal(false);

  constructor() {
    this.route.paramMap
      .pipe(
        switchMap((params) => {
          const id = params.get('id') ?? '';
          return this.api.getDestination(id).pipe(
            catchError(() => of(DESTINATIONS_FALLBACK.find((d) => d.id === id) ?? null)),
          );
        }),
      )
      .subscribe((dest) => {
        if (dest) {
          this.destination.set(dest);
          window.scrollTo({ top: 0 });
        } else {
          this.notFound.set(true);
        }
      });
  }

  protected formatPrice(value: number): string {
    return new Intl.NumberFormat('fr-FR').format(value);
  }
}
