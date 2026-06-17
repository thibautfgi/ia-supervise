import { Directive, ElementRef, OnInit, inject } from '@angular/core';

/**
 * Directive [appReveal] : ajoute la classe .is-visible quand l'element entre
 * dans le viewport (fade-in + slide-up au scroll). Utilise IntersectionObserver
 * pour rester performant. Respecte prefers-reduced-motion via le CSS global.
 */
@Directive({
  selector: '[appReveal]',
  standalone: true,
})
export class RevealDirective implements OnInit {
  private readonly el = inject(ElementRef<HTMLElement>);

  ngOnInit(): void {
    const node = this.el.nativeElement;
    node.classList.add('reveal');

    if (!('IntersectionObserver' in window)) {
      node.classList.add('is-visible');
      return;
    }

    const observer = new IntersectionObserver(
      (entries) => {
        entries.forEach((entry) => {
          if (entry.isIntersecting) {
            node.classList.add('is-visible');
            observer.unobserve(node);
          }
        });
      },
      { threshold: 0.15 },
    );

    observer.observe(node);
  }
}
