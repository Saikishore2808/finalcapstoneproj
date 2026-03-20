import { Component, OnInit, signal } from '@angular/core';
import { ActivatedRoute, Router } from '@angular/router';
import { BookingService, Show, Booking } from '../booking.service';

@Component({
  selector: 'app-seat-selection',
  imports: [],
  templateUrl: './seat-selection.html',
  styleUrl: './seat-selection.css'
})
export class SeatSelection implements OnInit {
  show = signal<Show | null>(null);
  rows = ['A', 'B', 'C', 'D', 'E', 'F', 'G', 'H', 'I', 'J'];
  seatsPerRow = 10;
  selectedSeats = signal<string[]>([]);
  bookedSeats = signal<string[]>([]);

  constructor(
    private route: ActivatedRoute,
    private router: Router,
    private bookingService: BookingService
  ) {}

  ngOnInit(): void {
    const showId = Number(this.route.snapshot.paramMap.get('showId'));
    this.bookingService.getShowById(showId).subscribe({
      next: (show) => this.show.set(show)
    });
    this.bookingService.getBookedSeatsByShow(showId).subscribe({
      next: (bookings: Booking[]) => {
        this.bookedSeats.set(bookings
          .filter(b => b.status === 'CONFIRMED')
          .flatMap(b => b.seats.split(',')));
      }
    });
  }

  getSeatId(row: string, num: number): string {
    return `${row}${num}`;
  }

  isSeatBooked(seatId: string): boolean {
    return this.bookedSeats().includes(seatId);
  }

  isSeatSelected(seatId: string): boolean {
    return this.selectedSeats().includes(seatId);
  }

  toggleSeat(seatId: string): void {
    if (this.isSeatBooked(seatId)) return;
    const current = [...this.selectedSeats()];
    const index = current.indexOf(seatId);
    if (index > -1) {
      current.splice(index, 1);
    } else {
      current.push(seatId);
    }
    this.selectedSeats.set(current);
  }

  getTotalPrice(): number {
    return this.selectedSeats().length * (this.show()?.price || 0);
  }

  proceedToPayment(): void {
    const s = this.show();
    if (this.selectedSeats().length === 0 || !s) return;
    const paymentData = {
      showId: s.id,
      seats: this.selectedSeats().join(','),
      numberOfSeats: this.selectedSeats().length,
      totalAmount: this.getTotalPrice(),
      movieTitle: s.movie.title,
      theatreName: s.theatre.name,
      showDate: s.showDate,
      showTime: s.showTime
    };
    sessionStorage.setItem('paymentData', JSON.stringify(paymentData));
    this.router.navigate(['/payment']);
  }

  getSeatNumbers(): number[] {
    return Array.from({ length: this.seatsPerRow }, (_, i) => i + 1);
  }
}
