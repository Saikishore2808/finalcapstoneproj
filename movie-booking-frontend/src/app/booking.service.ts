import { Injectable } from '@angular/core';
import { HttpClient, HttpHeaders } from '@angular/common/http';
import { Observable } from 'rxjs';
import { AuthService } from './auth.service';

export interface Show {
  id: number;
  movie: { id: number; title: string; genre: string; language: string; duration: number; rating: number; posterUrl: string };
  theatre: { id: number; name: string; location: string; totalSeats: number };
  showDate: string;
  showTime: string;
  price: number;
  availableSeats: number;
}

export interface Booking {
  id: number;
  user: { id: number; name: string; email: string };
  show: Show;
  seats: string;
  numberOfSeats: number;
  totalAmount: number;
  bookingDate: string;
  status: string;
  transactionId: string;
}

@Injectable({ providedIn: 'root' })
export class BookingService {
  private showUrl = 'http://localhost:8080/api/shows';
  private bookingUrl = 'http://localhost:8080/api/bookings';
  private adminUrl = 'http://localhost:8080/api/admin';

  constructor(private http: HttpClient, private authService: AuthService) {}

  private getHeaders(): HttpHeaders {
    const token = this.authService.getToken();
    return new HttpHeaders({
      'Content-Type': 'application/json',
      ...(token ? { Authorization: `Bearer ${token}` } : {})
    });
  }

  // Show APIs
  getShowsByMovie(movieId: number): Observable<Show[]> {
    return this.http.get<Show[]>(`${this.showUrl}/movie/${movieId}`);
  }

  getShowById(showId: number): Observable<Show> {
    return this.http.get<Show>(`${this.showUrl}/${showId}`);
  }

  getAllShows(): Observable<Show[]> {
    return this.http.get<Show[]>(this.showUrl);
  }

  // Booking APIs
  createBooking(data: { showId: number; seats: string; numberOfSeats: number; totalAmount: number; transactionId: string }): Observable<Booking> {
    return this.http.post<Booking>(this.bookingUrl, data, { headers: this.getHeaders() });
  }

  getMyBookings(): Observable<Booking[]> {
    return this.http.get<Booking[]>(`${this.bookingUrl}/my`, { headers: this.getHeaders() });
  }

  getBookingById(id: number): Observable<Booking> {
    return this.http.get<Booking>(`${this.bookingUrl}/${id}`, { headers: this.getHeaders() });
  }

  cancelBooking(id: number): Observable<Booking> {
    return this.http.put<Booking>(`${this.bookingUrl}/${id}/cancel`, {}, { headers: this.getHeaders() });
  }

  getBookedSeatsByShow(showId: number): Observable<Booking[]> {
    return this.http.get<Booking[]>(`${this.bookingUrl}/show/${showId}/booked-seats`, { headers: this.getHeaders() });
  }

  // Admin Show APIs
  addShow(show: any): Observable<Show> {
    return this.http.post<Show>(`${this.adminUrl}/shows`, show, { headers: this.getHeaders() });
  }

  deleteShow(id: number): Observable<any> {
    return this.http.delete(`${this.adminUrl}/shows/${id}`, { headers: this.getHeaders() });
  }
}
