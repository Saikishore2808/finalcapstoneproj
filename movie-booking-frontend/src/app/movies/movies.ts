import { Component, OnInit, signal, computed } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { Router } from '@angular/router';
import { MovieService, Movie } from '../movie.service';
import { BookingService, Show } from '../booking.service';

@Component({
  selector: 'app-movies',
  imports: [FormsModule],
  templateUrl: './movies.html',
  styleUrl: './movies.css'
})
export class Movies implements OnInit {
  movies = signal<Movie[]>([]);
  filteredMovies = signal<Movie[]>([]);
  genres = signal<string[]>([]);
  languages = signal<string[]>([]);
  selectedGenre = '';
  selectedLanguage = '';
  searchQuery = '';

  selectedMovie = signal<Movie | null>(null);
  shows = signal<Show[]>([]);

  constructor(
    private movieService: MovieService,
    private bookingService: BookingService,
    private router: Router
  ) {}

  ngOnInit(): void {
    this.loadMovies();
  }

  loadMovies(): void {
    this.movieService.getAllMovies().subscribe({
      next: (movies) => {
        const active = movies.filter(m => m.status === 'ACTIVE');
        this.movies.set(active);
        this.filteredMovies.set([...active]);
        this.genres.set([...new Set(active.map(m => m.genre))]);
        this.languages.set([...new Set(active.map(m => m.language))]);
      }
    });
  }

  applyFilters(): void {
    this.filteredMovies.set(this.movies().filter(m => {
      const matchGenre = !this.selectedGenre || m.genre === this.selectedGenre;
      const matchLang = !this.selectedLanguage || m.language === this.selectedLanguage;
      const matchSearch = !this.searchQuery || m.title.toLowerCase().includes(this.searchQuery.toLowerCase());
      return matchGenre && matchLang && matchSearch;
    }));
  }

  clearFilters(): void {
    this.selectedGenre = '';
    this.selectedLanguage = '';
    this.searchQuery = '';
    this.filteredMovies.set([...this.movies()]);
  }

  selectMovie(movie: Movie): void {
    this.selectedMovie.set(movie);
    this.bookingService.getShowsByMovie(movie.id).subscribe({
      next: (shows) => this.shows.set(shows)
    });
  }

  closeShows(): void {
    this.selectedMovie.set(null);
    this.shows.set([]);
  }

  bookShow(show: Show): void {
    this.router.navigate(['/seat-selection', show.id]);
  }
}
