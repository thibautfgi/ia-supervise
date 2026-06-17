/** Destination temporelle (miroir du record Java cote ai-moteur). */
export interface Destination {
  id: string;
  name: string;
  era: string;
  tagline: string;
  description: string;
  priceEuro: number;
  durationDays: number;
  image: string;
  video: string;
  highlights: string[];
}

/** Un message du chat. */
export interface ChatMessage {
  role: 'user' | 'assistant';
  content: string;
}

export interface ChatResponse {
  reply: string;
  fallback: boolean;
}

export interface RecommendationResponse {
  destination: Destination;
  explanation: string;
  score: number;
}

export interface ReservationRequest {
  fullName: string;
  email: string;
  destinationId: string;
  departureDate: string;
  travelers: number;
}

export interface ReservationResponse {
  confirmationNumber: string;
  destinationName: string;
  departureDate: string;
  travelers: number;
  totalPriceEuro: number;
  message: string;
}
