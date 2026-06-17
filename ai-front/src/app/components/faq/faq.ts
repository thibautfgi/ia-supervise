import { Component, signal } from '@angular/core';
import { RevealDirective } from '../../services/reveal.directive';

interface FaqItem {
  q: string;
  a: string;
}

@Component({
  selector: 'app-faq',
  standalone: true,
  imports: [RevealDirective],
  templateUrl: './faq.html',
  styleUrl: './faq.scss',
})
export class Faq {
  protected readonly openIndex = signal<number | null>(0);

  protected readonly items: FaqItem[] = [
    {
      q: 'Le voyage temporel est-il sans danger ?',
      a:
        'Absolument. Chaque depart est precede d\'un briefing de securite, et nos voyageurs ' +
        'sont equipes d\'une combinaison temporelle et accompagnes de guides experts. Une ' +
        'assurance paradoxe est incluse dans chaque formule.',
    },
    {
      q: 'Puis-je modifier le cours de l\'histoire ?',
      a:
        'Non. Nos voyages suivent un strict protocole d\'observation : vous vivez l\'epoque ' +
        'sans jamais en alterer la ligne temporelle. C\'est la garantie d\'un retour serein.',
    },
    {
      q: 'Quels sont les tarifs ?',
      a:
        'Paris 1889 a partir de 12 500 EUR, Florence 1504 a partir de 18 700 EUR et le ' +
        'Cretace a partir de 24 900 EUR par personne. Les tarifs incluent l\'encadrement, ' +
        'l\'equipement et l\'assurance.',
    },
    {
      q: 'Faut-il une preparation physique particuliere ?',
      a:
        'Aucune condition medicale specifique n\'est requise. Un briefing complet est realise ' +
        'avant le depart, et nos guides adaptent le rythme a chaque voyageur.',
    },
    {
      q: 'Comment choisir ma destination ?',
      a:
        'Utilisez notre conseiller IA (le quiz ci-dessus) ou discutez avec notre assistant ' +
        'virtuel en bas a droite : il vous orientera selon vos gouts en quelques questions.',
    },
  ];

  toggle(index: number): void {
    this.openIndex.update((current) => (current === index ? null : index));
  }
}
