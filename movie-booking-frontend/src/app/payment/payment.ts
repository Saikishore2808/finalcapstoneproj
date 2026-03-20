import { Component, OnInit, signal } from '@angular/core';
import { Router } from '@angular/router';
import { FormsModule } from '@angular/forms';
import { BookingService } from '../booking.service';

@Component({
  selector: 'app-payment',
  imports: [FormsModule],
  templateUrl: './payment.html',
  styleUrl: './payment.css'
})
export class Payment implements OnInit {
  paymentData = signal<any>(null);
  cardNumber = '';
  cardName = '';
  expiry = '';
  cvv = '';
  processing = signal(false);
  error = signal('');

  constructor(private bookingService: BookingService, private router: Router) {}

  ngOnInit(): void {
    const data = sessionStorage.getItem('paymentData');
    if (data) {
      this.paymentData.set(JSON.parse(data));
    } else {
      this.router.navigate(['/movies']);
    }
  }

  processPayment(): void {
    if (!this.cardNumber || !this.cardName || !this.expiry || !this.cvv) {
      this.error.set('Please fill all payment details');
      return;
    }

    this.processing.set(true);
    this.error.set('');

    const transactionId = 'TXN' + Date.now();
    const pd = this.paymentData();

    this.bookingService.createBooking({
      showId: pd.showId,
      seats: pd.seats,
      numberOfSeats: pd.numberOfSeats,
      totalAmount: pd.totalAmount,
      transactionId
    }).subscribe({
      next: (booking) => {
        sessionStorage.removeItem('paymentData');
        this.router.navigate(['/ticket', booking.id]);
      },
      error: (err) => {
        this.processing.set(false);
        this.error.set(err.error?.error || 'Payment failed. Please try again.');
      }
    });
  }
}
