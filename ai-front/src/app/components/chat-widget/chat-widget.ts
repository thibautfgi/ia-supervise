import {
  Component,
  ElementRef,
  effect,
  inject,
  signal,
  viewChild,
} from '@angular/core';
import { FormsModule } from '@angular/forms';
import { Api } from '../../services/api';
import { ChatMessage } from '../../models/destination';

@Component({
  selector: 'app-chat-widget',
  standalone: true,
  imports: [FormsModule],
  templateUrl: './chat-widget.html',
  styleUrl: './chat-widget.scss',
})
export class ChatWidget {
  private readonly api = inject(Api);

  protected readonly open = signal(false);
  protected readonly loading = signal(false);
  protected readonly draft = signal('');
  protected readonly messages = signal<ChatMessage[]>([
    {
      role: 'assistant',
      content:
        "Bonjour et bienvenue chez TimeTravel Agency ! Je suis votre assistant temporel. " +
        'Posez-moi vos questions sur nos destinations, nos tarifs ou pour choisir votre epoque ideale.',
    },
  ]);

  protected readonly suggestions = [
    'Quelle destination pour un amoureux d\'art ?',
    'Combien coute le voyage au Cretace ?',
    'Le voyage est-il dangereux ?',
  ];

  private readonly scrollArea = viewChild<ElementRef<HTMLElement>>('scrollArea');

  constructor() {
    // Auto-scroll vers le dernier message a chaque mise a jour.
    effect(() => {
      this.messages();
      this.loading();
      queueMicrotask(() => {
        const el = this.scrollArea()?.nativeElement;
        if (el) {
          el.scrollTop = el.scrollHeight;
        }
      });
    });
  }

  toggle(): void {
    this.open.update((v) => !v);
  }

  useSuggestion(text: string): void {
    this.draft.set(text);
    this.send();
  }

  send(): void {
    const text = this.draft().trim();
    if (!text || this.loading()) {
      return;
    }

    const userMsg: ChatMessage = { role: 'user', content: text };
    this.messages.update((m) => [...m, userMsg]);
    this.draft.set('');
    this.loading.set(true);

    this.api.chat(this.messages()).subscribe({
      next: (res) => {
        this.messages.update((m) => [...m, { role: 'assistant', content: res.reply }]);
        this.loading.set(false);
      },
      error: () => {
        this.messages.update((m) => [
          ...m,
          {
            role: 'assistant',
            content:
              "Je rencontre une perturbation temporelle (le serveur ne repond pas). " +
              'Reessayez dans un instant.',
          },
        ]);
        this.loading.set(false);
      },
    });
  }
}
