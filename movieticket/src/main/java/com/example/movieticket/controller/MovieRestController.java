package com.example.movieticket.controller;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.movieticket.dto.MovieRequest;
import com.example.movieticket.dto.MovieResponse;
import com.example.movieticket.entity.Movie;
import com.example.movieticket.repository.BookingRepository;
import com.example.movieticket.repository.MovieRepository;

import jakarta.validation.Valid;
@RestController @RequestMapping("/api/movies") public class MovieRestController {
 private final MovieRepository movies; private final BookingRepository bookings;
 public MovieRestController(MovieRepository m,BookingRepository b){movies=m;bookings=b;}
 private MovieResponse dto(Movie m){return new MovieResponse(m.getId(),m.getMovieName(),m.getLanguage(),m.getGenre(),m.getPrice(),m.getTotalSeats(),m.getAvailableSeats(),m.getDescription(),m.getPosterUrl(),m.getDurationMinutes(),m.getCertificate());}
 @GetMapping public List<MovieResponse> all(){return movies.findAll().stream().map(this::dto).toList();}
 @GetMapping("/{id}") public MovieResponse one(@PathVariable Long id){return dto(movies.findById(id).orElseThrow(()->new IllegalArgumentException("Movie not found")));}
 @PostMapping public ResponseEntity<MovieResponse> create(@Valid @RequestBody MovieRequest r){Movie m=new Movie(); apply(m,r);m.setAvailableSeats(r.totalSeats());return ResponseEntity.status(HttpStatus.CREATED).body(dto(movies.save(m)));}
 @PutMapping("/{id}") public MovieResponse update(@PathVariable Long id,@Valid @RequestBody MovieRequest r){Movie m=movies.findById(id).orElseThrow(()->new IllegalArgumentException("Movie not found"));int booked=m.getTotalSeats()-m.getAvailableSeats();if(r.totalSeats()<booked)throw new IllegalArgumentException("Total seats cannot be less than already booked seats ("+booked+").");apply(m,r);m.setAvailableSeats(r.totalSeats()-booked);return dto(movies.save(m));}
 private void apply(Movie m,MovieRequest r){m.setMovieName(r.movieName().trim());m.setLanguage(r.language());m.setGenre(r.genre());m.setPrice(r.price());m.setTotalSeats(r.totalSeats());m.setDescription(r.description());m.setPosterUrl(r.posterUrl());m.setDurationMinutes(r.durationMinutes());m.setCertificate(r.certificate());}
 @DeleteMapping("/{id}") public ResponseEntity<?> delete(@PathVariable Long id){if(!movies.existsById(id))throw new IllegalArgumentException("Movie not found");if(bookings.existsByMovieId(id))throw new IllegalArgumentException("This movie has bookings. Cancel those bookings before deleting the movie.");movies.deleteById(id);return ResponseEntity.noContent().build();}
}
