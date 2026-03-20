import { Component, OnInit, signal } from '@angular/core';
import { ActivatedRoute, RouterLink } from '@angular/router';
import { BookingService, Booking } from '../booking.service';

@Component({
  selector: 'app-ticket',
  imports: [RouterLink],
  templateUrl: './ticket.html',
  styleUrl: './ticket.css'
})
export class Ticket implements OnInit {
  booking = signal<Booking | null>(null);

  constructor(private route: ActivatedRoute, private bookingService: BookingService) {}

  ngOnInit(): void {
    const bookingId = Number(this.route.snapshot.paramMap.get('bookingId'));
    this.bookingService.getBookingById(bookingId).subscribe({
      next: (booking) => this.booking.set(booking)
    });
  }
}
