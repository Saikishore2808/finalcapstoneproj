import { Injectable } from '@angular/core';
import { HttpClient, HttpHeaders, HttpParams } from '@angular/common/http';
import { Observable } from 'rxjs';
import { AuthService } from './auth.service';

export interface Movie {
  id: number;
  title: string;
  genre: string;
  language: string;
  duration: number;
  rating: number;
  description: string;
  posterUrl: string;
  releaseDate: string;
  status: string;
}

@Injectable({ providedIn: 'root' })
export class MovieService {
  private apiUrl = 'http://localhost:8080/api/movies';
  private adminUrl = 'http://localhost:8080/api/admin/movies';

  constructor(private http: HttpClient, private authService: AuthService) {}

  private getHeaders(): HttpHeaders {
    const token = this.authService.getToken();
    return new HttpHeaders({
      'Content-Type': 'application/json',
      ...(token ? { Authorization: `Bearer ${token}` } : {})
    });
  }

  getAllMovies(): Observable<Movie[]> {
    return this.http.get<Movie[]>(this.apiUrl);
  }

  getMovieById(id: number): Observable<Movie> {
    return this.http.get<Movie>(`${this.apiUrl}/${id}`);
  }

  filterMovies(genre?: string, language?: string): Observable<Movie[]> {
    let params = new HttpParams();
    if (genre) params = params.set('genre', genre);
    if (language) params = params.set('language', language);
    return this.http.get<Movie[]>(`${this.apiUrl}/filter`, { params });
  }

  searchMovies(query: string): Observable<Movie[]> {
    return this.http.get<Movie[]>(`${this.apiUrl}/search`, { params: { query } });
  }

  getUpcomingMovies(): Observable<Movie[]> {
    return this.http.get<Movie[]>(`${this.apiUrl}/upcoming`);
  }

  addMovie(movie: Movie): Observable<Movie> {
    return this.http.post<Movie>(this.adminUrl, movie, { headers: this.getHeaders() });
  }

  updateMovie(id: number, movie: Movie): Observable<Movie> {
    return this.http.put<Movie>(`${this.adminUrl}/${id}`, movie, { headers: this.getHeaders() });
  }

  deleteMovie(id: number): Observable<any> {
    return this.http.delete(`${this.adminUrl}/${id}`, { headers: this.getHeaders() });
  }
}
