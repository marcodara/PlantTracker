import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { Misurazione } from '../models/misurazione.model';

@Injectable({
  providedIn: 'root'
})
export class MisurazioneService {
  private apiUrl = 'http://localhost:8080/api/misurazioni';

  constructor(private http: HttpClient) {}

  // Recupera tutte le misurazioni
  getAllMisurazioni(): Observable<Misurazione[]> {
    return this.http.get<Misurazione[]>(this.apiUrl);
  }

  // Recupera una misurazione per ID
  getMisurazioneById(id: number): Observable<Misurazione> {
    return this.http.get<Misurazione>(`${this.apiUrl}/${id}`);
  }

  // Recupera misurazioni per pianta
  getMisurazioniByPianta(piantaId: number): Observable<Misurazione[]> {
    return this.http.get<Misurazione[]>(`${this.apiUrl}/pianta/${piantaId}`);
  }

  // Recupera le ultime 10 misurazioni per pianta
  getUltimeMisurazioni(piantaId: number): Observable<Misurazione[]> {
    return this.http.get<Misurazione[]>(`${this.apiUrl}/pianta/${piantaId}/ultime`);
  }

  // Recupera misurazioni in un range di date
  getMisurazioniByDateRange(piantaId: number, start: string, end: string): Observable<Misurazione[]> {
    return this.http.get<Misurazione[]>(`${this.apiUrl}/pianta/${piantaId}/range`, {
      params: { start, end }
    });
  }

  // Crea una nuova misurazione
  createMisurazione(misurazione: Partial<Misurazione>): Observable<Misurazione> {
    return this.http.post<Misurazione>(this.apiUrl, misurazione);
  }

  // Aggiorna una misurazione esistente
  updateMisurazione(id: number, misurazione: Partial<Misurazione>): Observable<Misurazione> {
    return this.http.put<Misurazione>(`${this.apiUrl}/${id}`, misurazione);
  }

  // Elimina una misurazione
  deleteMisurazione(id: number): Observable<void> {
    return this.http.delete<void>(`${this.apiUrl}/${id}`);
  }
}