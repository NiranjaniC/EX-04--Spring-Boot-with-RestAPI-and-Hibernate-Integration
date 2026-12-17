package com.example.movie_api;


import com.example.movie_api.entity.Movie;
import com.example.movie_api.repository.MovieRepository;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;

import java.util.List;

@SpringBootApplication
public class MovieApiApplication {

    public static void main(String[] args) {
        SpringApplication.run(MovieApiApplication.class, args);
    }

    @Bean
    CommandLineRunner loadMovies(MovieRepository repo) {
        return args -> {
            if (repo.count() == 0) {

                repo.saveAll(List.of(
                    new Movie("Leo", "Action", 2023, 7.5, "Lokesh Kanagaraj"),
                    new Movie("Jailer", "Action", 2023, 7.2, "Nelson"),
                    new Movie("Vikram", "Action", 2022, 8.3, "Lokesh Kanagaraj"),
                    new Movie("Master", "Action", 2021, 7.3, "Lokesh Kanagaraj"),
                    new Movie("96", "Romance", 2018, 8.5, "C. Prem Kumar"),
                    new Movie("Kaithi", "Thriller", 2019, 8.4, "Lokesh Kanagaraj"),
                    new Movie("Jai Bhim", "Drama", 2021, 8.8, "T. J. Gnanavel"),
                    new Movie("Soorarai Pottru", "Drama", 2020, 8.7, "Sudha Kongara"),
                    new Movie("Interstellar", "Sci-Fi", 2014, 8.7, "Christopher Nolan"),
                    new Movie("Inception", "Sci-Fi", 2010, 8.8, "Christopher Nolan")
                ));

                System.out.println("10 Movies Inserted Successfully!");
            }
        };
    }
}

