import { Component, signal } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { Router, RouterLink } from '@angular/router';
import { AuthService } from '../auth.service';

@Component({
  selector: 'app-register',
  imports: [FormsModule, RouterLink],
  templateUrl: './register.html',
  styleUrl: './register.css'
})
export class Register {
  name = '';
  email = '';
  password = '';
  phone = '';
  error = signal('');
  loading = signal(false);

  constructor(private authService: AuthService, private router: Router) {}

  onSubmit(): void {
    this.error.set('');

    if (!this.name || !this.email || !this.password) {
      this.error.set('Please fill in all required fields.');
      return;
    }

    if (this.name.trim().length < 2) {
      this.error.set('Name must be at least 2 characters.');
      return;
    }

    const emailPattern = /^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\.[a-zA-Z]{2,}$/;
    if (!emailPattern.test(this.email)) {
      this.error.set('Please enter a valid email address.');
      return;
    }

    if (this.password.length < 6) {
      this.error.set('Password must be at least 6 characters.');
      return;
    }

    if (this.phone && !/^[0-9]{10}$/.test(this.phone)) {
      this.error.set('Phone number must be 10 digits.');
      return;
    }

    this.loading.set(true);
    this.authService.register({ name: this.name.trim(), email: this.email.trim(), password: this.password, phone: this.phone }).subscribe({
      next: () => {
        this.loading.set(false);
        this.router.navigate(['/movies']);
      },
      error: (err) => {
        this.loading.set(false);
        this.error.set(err.error?.error || 'Registration failed. Please try again.');
      }
    });
  }
}
