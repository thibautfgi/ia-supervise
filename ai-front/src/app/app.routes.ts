import { Routes } from '@angular/router';

export const routes: Routes = [
  {
    path: '',
    loadComponent: () => import('./pages/home/home').then((m) => m.Home),
    title: 'TimeTravel Agency — Voyages temporels de luxe',
  },
  {
    path: 'destination/:id',
    loadComponent: () =>
      import('./pages/destination-detail/destination-detail').then((m) => m.DestinationDetail),
    title: 'Destination — TimeTravel Agency',
  },
  { path: '**', redirectTo: '' },
];
