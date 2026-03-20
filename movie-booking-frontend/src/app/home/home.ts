import { Component, OnInit, signal } from '@angular/core';
import { RouterLink } from '@angular/router';
import { MovieService, Movie } from '../movie.service';

@Component({
  selector: 'app-home',
  imports: [RouterLink],
  templateUrl: './home.html',
  styleUrl: './home.css'
})
export class Home implements OnInit {
  movies = signal<Movie[]>([]);
  upcomingMovies = signal<Movie[]>([]);

  constructor(private movieService: MovieService) {}

  ngOnInit(): void {
    this.movieService.getAllMovies().subscribe({
      next: (movies) => {
        this.movies.set(movies.filter(m => m.status === 'ACTIVE').slice(0, 6));
      }
    });
    this.movieService.getUpcomingMovies().subscribe({
      next: (movies) => this.upcomingMovies.set(movies)
    });
  }
}
