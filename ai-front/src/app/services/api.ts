import { Injectable, inject } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { environment } from '../../environments/environment';
import {
  ChatMessage,
  ChatResponse,
  Destination,
  RecommendationResponse,
  ReservationRequest,
  ReservationResponse,
} from '../models/destination';

/**
 * Client HTTP unique vers le moteur Spring Boot (ai-moteur).
 * Centralise les appels : destinations, chat, recommandation, reservation.
 */
@Injectable({ providedIn: 'root' })
export class Api {
  private readonly http = inject(HttpClient);
  private readonly base = environment.apiBaseUrl;

  getDestinations(): Observable<Destination[]> {
    return this.http.get<Destination[]>(`${this.base}/destinations`);
  }

  getDestination(id: string): Observable<Destination> {
    return this.http.get<Destination>(`${this.base}/destinations/${id}`);
  }

  chat(messages: ChatMessage[]): Observable<ChatResponse> {
    return this.http.post<ChatResponse>(`${this.base}/chat`, { messages });
  }

  recommend(answers: string[]): Observable<RecommendationResponse> {
    return this.http.post<RecommendationResponse>(`${this.base}/recommendation`, { answers });
  }

  reserve(request: ReservationRequest): Observable<ReservationResponse> {
    return this.http.post<ReservationResponse>(`${this.base}/reservation`, request);
  }
}
