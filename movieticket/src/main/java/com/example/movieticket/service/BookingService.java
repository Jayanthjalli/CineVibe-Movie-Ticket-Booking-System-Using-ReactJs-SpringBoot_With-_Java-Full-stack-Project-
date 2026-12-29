package com.example.movieticket.service;
import java.math.BigDecimal;
import java.time.LocalDateTime;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.movieticket.entity.Booking;
import com.example.movieticket.entity.Movie;
import com.example.movieticket.repository.BookingRepository;
import com.example.movieticket.repository.MovieRepository;
@Service public class BookingService {
 private final BookingRepository bookings; private final MovieRepository movies;
 public BookingService(BookingRepository b,MovieRepository m){bookings=b;movies=m;}
 @Transactional public Booking bookTicket(String name,String mobile,Integer seats,Long movieId){
  Movie movie=movies.findById(movieId).orElseThrow(()->new IllegalArgumentException("Movie not found"));
  if(seats==null||seats<1) throw new IllegalArgumentException("Select at least one seat.");
  if(movie.getAvailableSeats()==null||seats>movie.getAvailableSeats()) throw new IllegalArgumentException("Only "+movie.getAvailableSeats()+" seats are available.");
  movie.setAvailableSeats(movie.getAvailableSeats()-seats); movies.save(movie);
  Booking b=new Booking(); b.setCustomerName(name.trim()); b.setMobile(mobile.trim()); b.setSeatsBooked(seats); b.setMovie(movie); b.setTotalAmount(movie.getPrice().multiply(BigDecimal.valueOf(seats))); b.setBookingDate(LocalDateTime.now()); return bookings.save(b);
 }
 @Transactional public void cancel(Long id){Booking b=bookings.findById(id).orElseThrow(()->new IllegalArgumentException("Booking not found")); Movie m=b.getMovie(); m.setAvailableSeats(Math.min(m.getTotalSeats(),m.getAvailableSeats()+b.getSeatsBooked())); movies.save(m); bookings.delete(b);}
}
