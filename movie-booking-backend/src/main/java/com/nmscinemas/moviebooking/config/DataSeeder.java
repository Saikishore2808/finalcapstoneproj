package com.nmscinemas.moviebooking.config;

import com.nmscinemas.moviebooking.model.Movie;
import com.nmscinemas.moviebooking.model.Show;
import com.nmscinemas.moviebooking.model.Theatre;
import com.nmscinemas.moviebooking.model.User;
import com.nmscinemas.moviebooking.repository.MovieRepository;
import com.nmscinemas.moviebooking.repository.ShowRepository;
import com.nmscinemas.moviebooking.repository.TheatreRepository;
import com.nmscinemas.moviebooking.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class DataSeeder implements CommandLineRunner {

    private final UserRepository userRepository;
    private final MovieRepository movieRepository;
    private final TheatreRepository theatreRepository;
    private final ShowRepository showRepository;
    private final PasswordEncoder passwordEncoder;

    public DataSeeder(UserRepository userRepository, MovieRepository movieRepository,
                      TheatreRepository theatreRepository, ShowRepository showRepository,
                      PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.movieRepository = movieRepository;
        this.theatreRepository = theatreRepository;
        this.showRepository = showRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void run(String... args) {
        if (userRepository.count() > 0) return;

        // Create admin user
        User admin = new User("Admin", "admin@nmscinemas.com",
                passwordEncoder.encode("admin123"), "9999999999", "ADMIN");
        userRepository.save(admin);

        // Create sample user
        User user = new User("John Doe", "john@example.com",
                passwordEncoder.encode("user123"), "9876543210", "USER");
        userRepository.save(user);

        // Create movies
        Movie m1 = new Movie();
        m1.setTitle("Inception");
        m1.setGenre("Sci-Fi");
        m1.setLanguage("English");
        m1.setDuration(148);
        m1.setRating(8.8);
        m1.setDescription("A thief who steals corporate secrets through dream-sharing technology is given the inverse task of planting an idea into the mind of a C.E.O.");
        m1.setPosterUrl("https://m.media-amazon.com/images/M/MV5BMjAxMzY3NjcxNF5BMl5BanBnXkFtZTcwNTI5OTM0Mw@@._V1_.jpg");
        m1.setReleaseDate("2010-07-16");
        m1.setStatus("ACTIVE");
        movieRepository.save(m1);

        Movie m2 = new Movie();
        m2.setTitle("The Dark Knight");
        m2.setGenre("Action");
        m2.setLanguage("English");
        m2.setDuration(152);
        m2.setRating(9.0);
        m2.setDescription("When the menace known as the Joker wreaks havoc on Gotham, Batman must fight to stop him.");
        m2.setPosterUrl("https://m.media-amazon.com/images/M/MV5BMTMxNTMwODM0NF5BMl5BanBnXkFtZTcwODAyMTk2Mw@@._V1_.jpg");
        m2.setReleaseDate("2008-07-18");
        m2.setStatus("ACTIVE");
        movieRepository.save(m2);

        Movie m3 = new Movie();
        m3.setTitle("Baahubali: The Beginning");
        m3.setGenre("Action");
        m3.setLanguage("Hindi");
        m3.setDuration(159);
        m3.setRating(8.0);
        m3.setDescription("In ancient India, an adventurous and daring man becomes involved in a battle of epic proportions.");
        m3.setPosterUrl("https://m.media-amazon.com/images/M/MV5BYWVlMjVhZWYtNWViNC00ODFkLTk1MmItYjU0NDZjNGRjZTVmXkEyXkFqcGdeQXVyODIwMDI1NjM@._V1_.jpg");
        m3.setReleaseDate("2015-07-10");
        m3.setStatus("ACTIVE");
        movieRepository.save(m3);

        Movie m4 = new Movie();
        m4.setTitle("3 Idiots");
        m4.setGenre("Comedy");
        m4.setLanguage("Hindi");
        m4.setDuration(170);
        m4.setRating(8.4);
        m4.setDescription("Two friends are searching for their long lost companion who inspired them to think differently.");
        m4.setPosterUrl("https://m.media-amazon.com/images/M/MV5BNTkyOGVjMGEtNmQzZi00NzFlLTlhOWQtODYyMDJlZDVlMDVkXkEyXkFqcGdeQXVyNjU0OTQ0OTY@._V1_.jpg");
        m4.setReleaseDate("2009-12-25");
        m4.setStatus("ACTIVE");
        movieRepository.save(m4);

        Movie m5 = new Movie();
        m5.setTitle("Interstellar");
        m5.setGenre("Sci-Fi");
        m5.setLanguage("English");
        m5.setDuration(169);
        m5.setRating(8.7);
        m5.setDescription("A team of explorers travel through a wormhole in space to ensure humanity's survival.");
        m5.setPosterUrl("https://m.media-amazon.com/images/M/MV5BZjdkOTU3MDktN2IxOS00OGEyLWFmMjktY2FiMmZkNWIyODZiXkEyXkFqcGdeQXVyMTMxODk2OTU@._V1_.jpg");
        m5.setReleaseDate("2014-11-07");
        m5.setStatus("ACTIVE");
        movieRepository.save(m5);

        Movie m6 = new Movie();
        m6.setTitle("Avatar 3");
        m6.setGenre("Sci-Fi");
        m6.setLanguage("English");
        m6.setDuration(180);
        m6.setRating(0);
        m6.setDescription("The next chapter in the Avatar saga. Coming soon to theatres.");
        m6.setPosterUrl("https://m.media-amazon.com/images/M/MV5BZDA0OGQxNTItMDZkMC00N2UyLTg3MzMtYTJmNjg3Nzk5MzRiXkEyXkFqcGdeQXVyMjUzOTY1NTc@._V1_.jpg");
        m6.setReleaseDate("2026-12-20");
        m6.setStatus("UPCOMING");
        movieRepository.save(m6);

        // Create theatres
        Theatre t1 = new Theatre();
        t1.setName("NMS Cinemas - Downtown");
        t1.setLocation("MG Road, Bangalore");
        t1.setTotalSeats(100);
        theatreRepository.save(t1);

        Theatre t2 = new Theatre();
        t2.setName("NMS Cinemas - Whitefield");
        t2.setLocation("Whitefield, Bangalore");
        t2.setTotalSeats(120);
        theatreRepository.save(t2);

        Theatre t3 = new Theatre();
        t3.setName("NMS Cinemas - Koramangala");
        t3.setLocation("Koramangala, Bangalore");
        t3.setTotalSeats(80);
        theatreRepository.save(t3);

        // Create shows
        createShow(m1, t1, "2026-03-21", "10:00 AM", 200.0, t1.getTotalSeats());
        createShow(m1, t1, "2026-03-21", "02:00 PM", 250.0, t1.getTotalSeats());
        createShow(m1, t2, "2026-03-21", "06:00 PM", 300.0, t2.getTotalSeats());
        createShow(m2, t1, "2026-03-21", "06:00 PM", 250.0, t1.getTotalSeats());
        createShow(m2, t2, "2026-03-21", "10:00 AM", 200.0, t2.getTotalSeats());
        createShow(m2, t3, "2026-03-21", "02:00 PM", 220.0, t3.getTotalSeats());
        createShow(m3, t3, "2026-03-21", "10:00 AM", 180.0, t3.getTotalSeats());
        createShow(m3, t1, "2026-03-22", "02:00 PM", 200.0, t1.getTotalSeats());
        createShow(m4, t2, "2026-03-22", "10:00 AM", 150.0, t2.getTotalSeats());
        createShow(m4, t3, "2026-03-22", "06:00 PM", 180.0, t3.getTotalSeats());
        createShow(m5, t1, "2026-03-22", "10:00 AM", 280.0, t1.getTotalSeats());
        createShow(m5, t2, "2026-03-22", "02:00 PM", 300.0, t2.getTotalSeats());

        System.out.println("=== Sample data loaded successfully ===");
        System.out.println("Admin login: admin@nmscinemas.com / admin123");
        System.out.println("User login: john@example.com / user123");
    }

    private void createShow(Movie movie, Theatre theatre, String date, String time,
                             double price, int seats) {
        Show show = new Show();
        show.setMovie(movie);
        show.setTheatre(theatre);
        show.setShowDate(date);
        show.setShowTime(time);
        show.setPrice(price);
        show.setAvailableSeats(seats);
        showRepository.save(show);
    }
}
