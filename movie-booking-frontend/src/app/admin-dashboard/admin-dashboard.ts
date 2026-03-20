import { Component, OnInit } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { MovieService, Movie } from '../movie.service';
import { TheatreService, Theatre } from '../theatre.service';
import { BookingService, Show } from '../booking.service';

@Component({
  selector: 'app-admin-dashboard',
  imports: [FormsModule],
  templateUrl: './admin-dashboard.html',
  styleUrl: './admin-dashboard.css'
})
export class AdminDashboard implements OnInit {
  activeTab = 'movies';

  // Movies
  movies: Movie[] = [];
  movieForm: Partial<Movie> = {};
  editingMovieId: number | null = null;

  // Theatres
  theatres: Theatre[] = [];
  theatreForm: Partial<Theatre> = {};
  editingTheatreId: number | null = null;

  // Shows
  shows: Show[] = [];
  showForm: any = {};

  message = '';
  messageType = '';

  constructor(
    private movieService: MovieService,
    private theatreService: TheatreService,
    private bookingService: BookingService
  ) {}

  ngOnInit(): void {
    this.loadAll();
  }

  loadAll(): void {
    this.movieService.getAllMovies().subscribe({ next: (m) => this.movies = m });
    this.theatreService.getAllTheatres().subscribe({ next: (t) => this.theatres = t });
    this.bookingService.getAllShows().subscribe({ next: (s) => this.shows = s });
  }

  showMessage(msg: string, type: string): void {
    this.message = msg;
    this.messageType = type;
    setTimeout(() => { this.message = ''; }, 3000);
  }

  // Movie CRUD
  saveMovie(): void {
    if (this.editingMovieId) {
      this.movieService.updateMovie(this.editingMovieId, this.movieForm as Movie).subscribe({
        next: () => {
          this.showMessage('Movie updated!', 'success');
          this.resetMovieForm();
          this.loadAll();
        },
        error: () => this.showMessage('Failed to update movie', 'error')
      });
    } else {
      this.movieService.addMovie(this.movieForm as Movie).subscribe({
        next: () => {
          this.showMessage('Movie added!', 'success');
          this.resetMovieForm();
          this.loadAll();
        },
        error: () => this.showMessage('Failed to add movie', 'error')
      });
    }
  }

  editMovie(movie: Movie): void {
    this.editingMovieId = movie.id;
    this.movieForm = { ...movie };
  }

  deleteMovie(id: number): void {
    if (confirm('Delete this movie?')) {
      this.movieService.deleteMovie(id).subscribe({
        next: () => { this.showMessage('Movie deleted!', 'success'); this.loadAll(); }
      });
    }
  }

  resetMovieForm(): void {
    this.movieForm = {};
    this.editingMovieId = null;
  }

  // Theatre CRUD
  saveTheatre(): void {
    if (this.editingTheatreId) {
      this.theatreService.updateTheatre(this.editingTheatreId, this.theatreForm as Theatre).subscribe({
        next: () => {
          this.showMessage('Theatre updated!', 'success');
          this.resetTheatreForm();
          this.loadAll();
        },
        error: () => this.showMessage('Failed to update theatre', 'error')
      });
    } else {
      this.theatreService.addTheatre(this.theatreForm as Theatre).subscribe({
        next: () => {
          this.showMessage('Theatre added!', 'success');
          this.resetTheatreForm();
          this.loadAll();
        },
        error: () => this.showMessage('Failed to add theatre', 'error')
      });
    }
  }

  editTheatre(theatre: Theatre): void {
    this.editingTheatreId = theatre.id;
    this.theatreForm = { ...theatre };
  }

  deleteTheatre(id: number): void {
    if (confirm('Delete this theatre?')) {
      this.theatreService.deleteTheatre(id).subscribe({
        next: () => { this.showMessage('Theatre deleted!', 'success'); this.loadAll(); }
      });
    }
  }

  resetTheatreForm(): void {
    this.theatreForm = {};
    this.editingTheatreId = null;
  }

  // Show CRUD
  addShow(): void {
    const showData = {
      movie: { id: this.showForm.movieId },
      theatre: { id: this.showForm.theatreId },
      showDate: this.showForm.showDate,
      showTime: this.showForm.showTime,
      price: this.showForm.price
    };
    this.bookingService.addShow(showData).subscribe({
      next: () => {
        this.showMessage('Show added!', 'success');
        this.showForm = {};
        this.loadAll();
      },
      error: () => this.showMessage('Failed to add show', 'error')
    });
  }

  deleteShow(id: number): void {
    if (confirm('Delete this show?')) {
      this.bookingService.deleteShow(id).subscribe({
        next: () => { this.showMessage('Show deleted!', 'success'); this.loadAll(); }
      });
    }
  }
}
