import { Component, computed, inject, signal } from '@angular/core';
import { RouterLink } from '@angular/router';
import { Api } from '../../services/api';
import { RecommendationResponse } from '../../models/destination';
import { DESTINATIONS_FALLBACK } from '../../services/destinations.data';
import { RevealDirective } from '../../services/reveal.directive';

interface Option {
  label: string;
  profile: 'culture' | 'nature' | 'elegance';
}

interface Question {
  text: string;
  options: Option[];
}

@Component({
  selector: 'app-quiz',
  standalone: true,
  imports: [RouterLink, RevealDirective],
  templateUrl: './quiz.html',
  styleUrl: './quiz.scss',
})
export class Quiz {
  private readonly api = inject(Api);

  protected readonly questions: Question[] = [
    {
      text: 'Quel type d\'experience recherchez-vous ?',
      options: [
        { label: 'Culturelle et artistique', profile: 'culture' },
        { label: 'Aventure et nature', profile: 'nature' },
        { label: 'Elegance et raffinement', profile: 'elegance' },
      ],
    },
    {
      text: 'Votre periode preferee ?',
      options: [
        { label: 'Histoire moderne (XIXe-XXe siecle)', profile: 'elegance' },
        { label: 'Temps anciens et origines', profile: 'nature' },
        { label: 'Renaissance et classicisme', profile: 'culture' },
      ],
    },
    {
      text: 'Vous preferez :',
      options: [
        { label: "L'effervescence urbaine", profile: 'elegance' },
        { label: 'La nature sauvage', profile: 'nature' },
        { label: "L'art et l'architecture", profile: 'culture' },
      ],
    },
    {
      text: 'Votre activite ideale :',
      options: [
        { label: 'Visiter des monuments', profile: 'elegance' },
        { label: 'Observer la faune', profile: 'nature' },
        { label: 'Explorer des musees', profile: 'culture' },
      ],
    },
  ];

  protected readonly step = signal(0);
  protected readonly answers = signal<string[]>([]);
  protected readonly result = signal<RecommendationResponse | null>(null);
  protected readonly loading = signal(false);

  protected readonly progress = computed(() =>
    Math.round((this.step() / this.questions.length) * 100),
  );

  protected readonly currentQuestion = computed(() => this.questions[this.step()]);

  choose(profile: string): void {
    const updated = [...this.answers(), profile];
    this.answers.set(updated);

    if (this.step() + 1 < this.questions.length) {
      this.step.update((s) => s + 1);
    } else {
      this.submit(updated);
    }
  }

  private submit(answers: string[]): void {
    this.loading.set(true);
    this.api.recommend(answers).subscribe({
      next: (res) => {
        this.result.set(res);
        this.loading.set(false);
      },
      error: () => {
        this.result.set(this.localFallback(answers));
        this.loading.set(false);
      },
    });
  }

  /** Recommandation locale si le backend est indisponible. */
  private localFallback(answers: string[]): RecommendationResponse {
    const counts: Record<string, number> = { culture: 0, nature: 0, elegance: 0 };
    answers.forEach((a) => (counts[a] = (counts[a] ?? 0) + 1));
    const top = Object.entries(counts).sort((a, b) => b[1] - a[1])[0][0];
    const map: Record<string, string> = {
      culture: 'florence-1504',
      nature: 'cretace',
      elegance: 'paris-1889',
    };
    const dest =
      DESTINATIONS_FALLBACK.find((d) => d.id === map[top]) ?? DESTINATIONS_FALLBACK[0];
    const percent = Math.round((counts[top] / answers.length) * 100);
    return {
      destination: dest,
      score: percent,
      explanation:
        `Votre destination ideale : ${dest.name} (compatibilite ${percent}%). ` +
        `${dest.tagline}. A partir de ${dest.priceEuro} euros par personne.`,
    };
  }

  restart(): void {
    this.step.set(0);
    this.answers.set([]);
    this.result.set(null);
  }
}
