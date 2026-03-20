import { Routes } from '@angular/router';
import { authGuard, adminGuard } from './admin.guard';

export const routes: Routes = [
  { path: '', redirectTo: '/home', pathMatch: 'full' },
  { path: 'home', loadComponent: () => import('./home/home').then(m => m.Home) },
  { path: 'login', loadComponent: () => import('./login/login').then(m => m.Login) },
  { path: 'register', loadComponent: () => import('./register/register').then(m => m.Register) },
  { path: 'movies', loadComponent: () => import('./movies/movies').then(m => m.Movies) },
  { path: 'seat-selection/:showId', loadComponent: () => import('./seat-selection/seat-selection').then(m => m.SeatSelection), canActivate: [authGuard] },
  { path: 'payment', loadComponent: () => import('./payment/payment').then(m => m.Payment), canActivate: [authGuard] },
  { path: 'ticket/:bookingId', loadComponent: () => import('./ticket/ticket').then(m => m.Ticket), canActivate: [authGuard] },
  { path: 'my-bookings', loadComponent: () => import('./my-bookings/my-bookings').then(m => m.MyBookings), canActivate: [authGuard] },
  { path: 'admin/login', loadComponent: () => import('./admin-login/admin-login').then(m => m.AdminLogin) },
  { path: 'admin/dashboard', loadComponent: () => import('./admin-dashboard/admin-dashboard').then(m => m.AdminDashboard), canActivate: [adminGuard] },
  { path: '**', redirectTo: '/home' }
];
