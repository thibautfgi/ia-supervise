import { Component } from '@angular/core';
import { Hero } from '../../components/hero/hero';
import { Destinations } from '../../components/destinations/destinations';
import { Quiz } from '../../components/quiz/quiz';
import { Reservation } from '../../components/reservation/reservation';
import { Faq } from '../../components/faq/faq';
import { RevealDirective } from '../../services/reveal.directive';

@Component({
  selector: 'app-home',
  standalone: true,
  imports: [Hero, Destinations, Quiz, Reservation, Faq, RevealDirective],
  templateUrl: './home.html',
  styleUrl: './home.scss',
})
export class Home {
  protected readonly stats = [
    { value: '3', label: 'epoques d\'exception' },
    { value: '100%', label: 'retour garanti' },
    { value: '24/7', label: 'assistant IA' },
  ];
}
