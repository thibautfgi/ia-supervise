import { Destination } from '../models/destination';

/**
 * Copie locale du catalogue (miroir du backend ai-moteur).
 * Sert de FALLBACK si l'API est indisponible (ex: service Render en veille),
 * afin que la galerie s'affiche toujours. La source de verite reste le backend.
 */
export const DESTINATIONS_FALLBACK: Destination[] = [
  {
    id: 'paris-1889',
    name: 'Paris 1889',
    era: 'Belle Epoque',
    tagline: "L'elegance de l'Exposition Universelle",
    description:
      "Plongez dans le Paris flamboyant de 1889, au coeur de l'Exposition Universelle. " +
      "Assistez a l'inauguration de la Tour Eiffel, flanez sur les grands boulevards " +
      "illumines et savourez l'art de vivre de la Belle Epoque.",
    priceEuro: 12500,
    durationDays: 4,
    image: 'assets/images/paris.jpg',
    video: 'assets/videos/paris.mp4',
    highlights: [
      'Inauguration de la Tour Eiffel',
      'Exposition Universelle de 1889',
      'Cabarets et cafes de Montmartre',
      'Diner gastronomique Belle Epoque',
    ],
  },
  {
    id: 'cretace',
    name: 'Cretace',
    era: "-65 millions d'annees",
    tagline: 'Face a face avec les geants de la prehistoire',
    description:
      'Remontez 65 millions d\'annees en arriere, a la fin du Cretace. Observez les ' +
      'derniers grands dinosaures dans leur habitat naturel et vivez une aventure ' +
      'd\'exception sous haute securite, encadree par nos guides paleontologues.',
    priceEuro: 24900,
    durationDays: 5,
    image: 'assets/images/cretace.jpg',
    video: 'assets/videos/cretace.mp4',
    highlights: [
      'Observation de Tyrannosaures en milieu sauvage',
      'Safari prehistorique securise',
      'Forets primaires et faune geante',
      'Bivouac sous les etoiles du Cretace',
    ],
  },
  {
    id: 'florence-1504',
    name: 'Florence 1504',
    era: 'Renaissance italienne',
    tagline: "Au berceau de l'art et du genie",
    description:
      'Decouvrez Florence en 1504, au sommet de la Renaissance. Rencontrez les maitres ' +
      'qui ont change l\'histoire de l\'art, assistez a l\'installation du David de ' +
      'Michel-Ange et arpentez les ateliers ou naissent les chefs-d\'oeuvre.',
    priceEuro: 18700,
    durationDays: 4,
    image: 'assets/images/florence.jpg',
    video: 'assets/videos/florence.mp4',
    highlights: [
      'Installation du David de Michel-Ange',
      'Ateliers des maitres de la Renaissance',
      'Palais et jardins des Medicis',
      'Banquet florentin et musique d\'epoque',
    ],
  },
];
