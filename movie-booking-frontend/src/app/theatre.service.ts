import { Injectable } from '@angular/core';
import { HttpClient, HttpHeaders } from '@angular/common/http';
import { Observable } from 'rxjs';
import { AuthService } from './auth.service';

export interface Theatre {
  id: number;
  name: string;
  location: string;
  totalSeats: number;
}

@Injectable({ providedIn: 'root' })
export class TheatreService {
  private apiUrl = 'http://localhost:8080/api/theatres';
  private adminUrl = 'http://localhost:8080/api/admin/theatres';

  constructor(private http: HttpClient, private authService: AuthService) {}

  private getHeaders(): HttpHeaders {
    const token = this.authService.getToken();
    return new HttpHeaders({
      'Content-Type': 'application/json',
      ...(token ? { Authorization: `Bearer ${token}` } : {})
    });
  }

  getAllTheatres(): Observable<Theatre[]> {
    return this.http.get<Theatre[]>(this.apiUrl);
  }

  getTheatreById(id: number): Observable<Theatre> {
    return this.http.get<Theatre>(`${this.apiUrl}/${id}`);
  }

  addTheatre(theatre: Theatre): Observable<Theatre> {
    return this.http.post<Theatre>(this.adminUrl, theatre, { headers: this.getHeaders() });
  }

  updateTheatre(id: number, theatre: Theatre): Observable<Theatre> {
    return this.http.put<Theatre>(`${this.adminUrl}/${id}`, theatre, { headers: this.getHeaders() });
  }

  deleteTheatre(id: number): Observable<any> {
    return this.http.delete(`${this.adminUrl}/${id}`, { headers: this.getHeaders() });
  }
}
